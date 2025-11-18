package io.kestra.plugin.apipie_ai.vectors;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.kestra.core.models.annotations.Plugin;
import io.kestra.core.models.property.Property;
import io.kestra.core.models.tasks.RunnableTask;
import io.kestra.core.runners.RunContext;
import io.kestra.plugin.apipie_ai.base.AbstractVectorTask;
import io.kestra.plugin.apipie_ai.utils.HttpUtils;
import io.kestra.plugin.core.http.Request;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;
import java.util.Map;

@SuperBuilder
@ToString
@EqualsAndHashCode
@Getter
@NoArgsConstructor
@Schema(
    title = "Description Here.",
    description = "Longer Description Here."
)
@Plugin(
    examples = {
        @io.kestra.core.models.annotations.Example(
            title = "Description",
            code = { "model: \"model\"" }
        )
    }
)
public class DeleteVectorCollection extends AbstractVectorTask implements RunnableTask<DeleteVectorCollection.Output> {

    @NotBlank
    private Property<Boolean> deleteAll;

    private Property<List<String>> ids;

    @Override
    public DeleteVectorCollection.Output run(RunContext runContext) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        ObjectNode root = mapper.createObjectNode();

        root.put("collection_name", String.valueOf(collectionName));
        root.put("delete_all", String.valueOf(deleteAll));

        if (ids != null) {
            List<String> rendered = runContext.render(ids).asList(String.class);

            ArrayNode idArray = root.putArray("ids");
            rendered.forEach(idArray::add);
        }

        String jsonBody = mapper.writeValueAsString(root);
        Property<Map<CharSequence, CharSequence>> headers = HttpUtils.formatHeader(String.valueOf(apiKey));

        Request request = Request.builder()
            .uri(Property.ofValue("https://apipie.ai/vectors/delete"))
            .method(Property.ofValue("POST"))
            .body(Property.ofValue(jsonBody))
            .headers(headers)
            .build();

        Request.Output response = request.run(runContext);

        return DeleteVectorCollection.Output.builder()
            .responseCode(response.getCode())
            .data(response.getBody().toString())
            .build();
    }

    @Builder
    @Getter
    public static class Output implements io.kestra.core.models.tasks.Output {
        @Schema(
            title = "Short description for this output",
            description = "Full description of this output"
        )
        private final Integer responseCode;
        private final String data;
    }
}
