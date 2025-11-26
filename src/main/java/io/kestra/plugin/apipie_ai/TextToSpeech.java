package io.kestra.plugin.apipie_ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.kestra.core.models.annotations.Plugin;
import io.kestra.core.models.property.Property;
import io.kestra.core.models.tasks.RunnableTask;
import io.kestra.core.runners.RunContext;
import io.kestra.plugin.apipie_ai.base.AbstractModelTask;
import io.kestra.plugin.apipie_ai.utils.HttpUtils;
import io.kestra.plugin.core.http.Download;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.net.URI;
import java.util.Map;

@SuperBuilder
@ToString
@EqualsAndHashCode
@Getter
@NoArgsConstructor
@Schema(
    title = "Sends a Chat Completion request.",
    description = "Use this to chat with LLM models."
)
@Plugin(
    examples = {
        @io.kestra.core.models.annotations.Example(
            title = "Description",
            code = { "model: \"model\"" }
        )
    }
)

public class TextToSpeech extends AbstractModelTask implements RunnableTask<TextToSpeech.Output> {

    @NotBlank
    private Property<String> provider;

    @NotBlank
    private Property<String> voice;

    private Property<Float> stability;

    private Property<Float> similarityBoost;

    private Property<Float> style;

    private Property<Boolean> speakerBoost;

    private Property<String> responseFormat;

    private Property<Float> speed;

    private Property<Boolean> stream;

    @Override
    public TextToSpeech.Output run(RunContext runContext) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        ObjectNode root = mapper.createObjectNode();

        root.put("provider", String.valueOf(provider));
        root.put("model", String.valueOf(model));
        root.put("input", String.valueOf(input));
        root.put("voice", String.valueOf(voice));

        ObjectNode addSettings = root.putArray("voiceSettings").addObject();
        if (stability != null) { addSettings.put("stability", String.valueOf(stability)); }
        if (similarityBoost != null) { addSettings.put("similarity_boost", String.valueOf(similarityBoost)); }
        if (style != null) { addSettings.put("style", String.valueOf(style)); }
        if (speakerBoost != null) { addSettings.put("use_speaker_boost", String.valueOf(speakerBoost)); }

        if (responseFormat != null) { addSettings.put("response_format", String.valueOf(responseFormat)); }
        if (speed != null) { addSettings.put("speed", String.valueOf(speed)); }
        if (stream != null) { addSettings.put("stream", String.valueOf(stream)); }

        String jsonBody = mapper.writeValueAsString(root);
        Property<Map<CharSequence, CharSequence>> headers = HttpUtils.formatHeader(String.valueOf(apiKey));

        io.kestra.plugin.core.http.Download download = io.kestra.plugin.core.http.Download.builder()
            .uri(Property.ofValue("https://apipie.ai/v1/audio/speech"))
            .method(Property.ofValue("POST"))
            .body(Property.ofValue(jsonBody))
            .headers(headers)
            .build();

        Download.Output response = download.run(runContext);

        return TextToSpeech.Output.builder()
            .responseCode(response.getCode())
            .uri(response.getUri())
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
        private final URI uri;
    }
}
