package io.kestra.plugin.apipie_ai;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.kestra.core.models.annotations.Plugin;
import io.kestra.core.models.property.Property;
import io.kestra.core.models.tasks.RunnableTask;
import io.kestra.core.models.tasks.Task;
import io.kestra.core.runners.RunContext;
import io.kestra.plugin.core.http.Request;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.SuperBuilder;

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
public class ChatCompletion extends Task implements RunnableTask<ChatCompletion.Output> {

    @NotNull
    private Property<String> apiKey;

    @Schema(
        title = "Filter used for finding models",
        description = "The filter is appended to the default model url. If left blank, all unique id models will be returned."
    )
    @NotNull
    private Property<String> model;

    @NotNull
    private Property<String> input;

    private Property<String> instruction;

    @Min(1)
    private Property<Integer> maxTokens;

    @Min(0)
    @Max(2)
    private Property<Float> temperature;

    private Property<String> seed;

    @Min(0)
    private Property<Float> topP;

    @Min(0)
    private Property<Integer> topK;

    @Min(-2)
    @Max(2)
    private Property<Float> frequencyPenalty;

    @Min(-2)
    @Max(2)
    private Property<Float> presencePenalty;

    @Min(0)
    @Max(2)
    private Property<Float> repetitionPenalty;

    private Enums.ReasoningEffort reasoningEffort;

    @Override
    public ChatCompletion.Output run(RunContext runContext) throws Exception {
        String apiUrl = "https://apipie.ai/v1/chat/completions";

        ObjectMapper mapper = new ObjectMapper();
        ObjectNode root = mapper.createObjectNode();

        root.put("model", String.valueOf(model));

        ArrayNode msgs = root.putArray("messages");

        ObjectNode msg1 = msgs.addObject();
        msg1.put("role", "user");
        msg1.put("content", String.valueOf(input));

        if (instruction != null) {
            ObjectNode msg2 = msgs.addObject();
            msg2.put("role", "system");
            msg2.put("content", String.valueOf(instruction));
        }

        if (maxTokens != null) { root.put("max_tokens", String.valueOf(maxTokens)); }
        if (temperature != null) { root.put("temperature", String.valueOf(temperature)); }
        if (seed != null) { root.put("seed", String.valueOf(seed)); }
        if (topP != null) { root.put("top_p", String.valueOf(topP)); }
        if (topK != null) { root.put("top_k", String.valueOf(topK)); }
        if (frequencyPenalty != null) { root.put("frequency_penalty", String.valueOf(frequencyPenalty)); }
        if (presencePenalty != null) { root.put("presence_penalty", String.valueOf(presencePenalty)); }
        if (repetitionPenalty != null) { root.put("repetition_penalty", String.valueOf(repetitionPenalty)); }
        if (reasoningEffort != null) { root.put("reasoning_effort", String.valueOf(reasoningEffort)); }

        String jsonBody = mapper.writeValueAsString(root);

        Property<Map<CharSequence, CharSequence>> headers = Property.ofValue(Map.of(
            "Content-Type", "application/json",
            "Accept", "application/json",
            "Authorization", "Bearer " + String.valueOf(apiKey)
        ));

        io.kestra.plugin.core.http.Request request = io.kestra.plugin.core.http.Request.builder()
            .uri(Property.ofValue(apiUrl))
            .method(Property.ofValue("POST"))
            .body(Property.ofValue(jsonBody))
            .headers(headers)
            .build();

        Request.Output response = request.run(runContext);

        return ChatCompletion.Output.builder()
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

