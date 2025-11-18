package io.kestra.plugin.apipie_ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.kestra.core.models.annotations.Plugin;
import io.kestra.core.models.property.Property;
import io.kestra.core.models.tasks.RunnableTask;
import io.kestra.core.runners.RunContext;
import io.kestra.plugin.apipie_ai.base.AbstractModelTask;
import io.kestra.plugin.apipie_ai.utils.HttpUtils;
import io.kestra.plugin.core.http.Request;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Map;

@SuperBuilder
@ToString
@EqualsAndHashCode
@Getter
@NoArgsConstructor
@Schema(
    title = "Short description for this task",
    description = "Full description of this task"
)
@Plugin(
    examples = {
        @io.kestra.core.models.annotations.Example(
            title = "Simple revert",
            code = { "format: \"Text to be reverted\"" }
        )
    }
)
public class CreateEmbeddings extends AbstractModelTask implements RunnableTask<CreateEmbeddings.Output> {

    private Property<String> encodingFormat;

    private Property<Integer> dimensions;

    @Override
    public CreateEmbeddings.Output run(RunContext runContext) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        ObjectNode root = mapper.createObjectNode();

        root.put("model", String.valueOf(model));
        root.put("input", String.valueOf(input));

        if (encodingFormat != null) { root.put("encoding_format", String.valueOf(encodingFormat)); }
        if (dimensions != null) { root.put("dimensions", String.valueOf(dimensions)); }

        String jsonBody = mapper.writeValueAsString(root);
        Property<Map<CharSequence, CharSequence>> headers = HttpUtils.formatHeader(String.valueOf(apiKey));

        io.kestra.plugin.core.http.Request request = io.kestra.plugin.core.http.Request.builder()
            .uri(Property.ofValue("https://apipie.ai/v1/embeddings"))
            .method(Property.ofValue("POST"))
            .body(Property.ofValue(jsonBody))
            .headers(headers)
            .build();

        Request.Output response = request.run(runContext);

        return CreateEmbeddings.Output.builder()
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
        private final String data;
    }
}
