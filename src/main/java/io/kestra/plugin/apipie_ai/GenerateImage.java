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

import java.util.List;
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
public class GenerateImage extends AbstractModelTask implements RunnableTask<GenerateImage.Output> {

    private Property<String> size;

    private Property<String> quality;

    private Property<String> responseFormat;

    private Property<String> style;

    private Property<String> imageURL;

    private Property<Integer> seed;

    private Property<Integer> steps;

    private Property<List<String>> loras;

    private Property<Float> strength;

    private Property<String> aspectRatio;

    @Override
    public GenerateImage.Output run(RunContext runContext) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        ObjectNode root = mapper.createObjectNode();

        root.put("model", String.valueOf(model));

        root.put("prompt", String.valueOf(input));

        if (size != null) { root.put("size", String.valueOf(size)); }
        if (quality != null) { root.put("quality", String.valueOf(quality)); }
        if (responseFormat != null) { root.put("response_format", String.valueOf(responseFormat)); }
        if (style != null) { root.put("style", String.valueOf(style)); }
        if (imageURL != null) { root.put("image", String.valueOf(imageURL)); }
        if (seed != null) { root.put("seed", String.valueOf(seed)); }
        if (steps != null) { root.put("steps", String.valueOf(steps)); }
        if (loras != null) { root.put("loras", String.valueOf(loras)); }
        if (strength != null) { root.put("strength", String.valueOf(strength)); }
        if (aspectRatio != null) { root.put("aspect_ratio", String.valueOf(aspectRatio)); }

        String jsonBody = mapper.writeValueAsString(root);
        Property<Map<CharSequence, CharSequence>> headers = HttpUtils.formatHeader(String.valueOf(apiKey));

        io.kestra.plugin.core.http.Request request = io.kestra.plugin.core.http.Request.builder()
            .uri(Property.ofValue("https://apipie.ai/v1/images/generations"))
            .method(Property.ofValue("POST"))
            .body(Property.ofValue(jsonBody))
            .headers(headers)
            .build();

        Request.Output response = request.run(runContext);

        return GenerateImage.Output.builder()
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
