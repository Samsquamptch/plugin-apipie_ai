package io.kestra.plugin.apipie_ai.vectors;

import io.kestra.core.models.annotations.Plugin;
import io.kestra.core.models.property.Property;
import io.kestra.core.models.tasks.RunnableTask;
import io.kestra.core.runners.RunContext;
import io.kestra.plugin.apipie_ai.base.AbstractBaseTask;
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
public class ListVectorCollections extends AbstractBaseTask implements RunnableTask<ListVectorCollections.Output> {

    @Override
    public ListVectorCollections.Output run(RunContext runContext) throws Exception {

        Property<Map<CharSequence, CharSequence>> headers = HttpUtils.formatHeader(String.valueOf(apiKey));

        Request request = Request.builder()
            .uri(Property.ofValue("https://apipie.ai/vectors/listcollections"))
            .method(Property.ofValue("POST"))
            .body(Property.ofValue("{}"))
            .headers(headers)
            .build();

        Request.Output response = request.run(runContext);

        return ListVectorCollections.Output.builder()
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
