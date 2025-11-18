package io.kestra.plugin.apipie_ai.vectors;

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
public class GetVectorRecord extends AbstractVectorTask implements RunnableTask<GetVectorRecord.Output> {

    @NotBlank
    private Property<String> vectorId;

    @Override
    public GetVectorRecord.Output run(RunContext runContext) throws Exception {

        String urlFilter = "?collection_name=" + collectionName + "&ids=" + vectorId;

        Property<Map<CharSequence, CharSequence>> headers = HttpUtils.formatHeader(String.valueOf(apiKey));

        Request request = Request.builder()
            .uri(Property.ofValue("https://apipie.ai/vectors/fetch" + urlFilter))
            .method(Property.ofValue("GET"))
            .body(Property.ofValue(""))
            .headers(headers)
            .build();

        Request.Output response = request.run(runContext);

        return GetVectorRecord.Output.builder()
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
