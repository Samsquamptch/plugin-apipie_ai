package io.kestra.plugin.apipie_ai.vectors;

import com.fasterxml.jackson.databind.ObjectMapper;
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
public class ListVectorIDsInCollection extends AbstractVectorTask implements RunnableTask<ListVectorIDsInCollection.Output> {

    private Property<Integer> limit;

    private Property<String> prefix;

    private Property<String> paginationToken;

    @Override
    public ListVectorIDsInCollection.Output run(RunContext runContext) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        ObjectNode root = mapper.createObjectNode();

        root.put("collection_name", String.valueOf(collectionName));
        if (limit != null) { root.put("limit", String.valueOf(limit)); }
        if (prefix != null) { root.put("prefix", String.valueOf(prefix)); }
        if (paginationToken != null) { root.put("pagination_token", String.valueOf(paginationToken)); }

        String jsonBody = mapper.writeValueAsString(root);
        Property<Map<CharSequence, CharSequence>> headers = HttpUtils.formatHeader(String.valueOf(apiKey));

        Request request = Request.builder()
            .uri(Property.ofValue("https://apipie.ai/vectors/list"))
            .method(Property.ofValue("POST"))
            .body(Property.ofValue(jsonBody))
            .headers(headers)
            .build();

        Request.Output response = request.run(runContext);

        return ListVectorIDsInCollection.Output.builder()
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
