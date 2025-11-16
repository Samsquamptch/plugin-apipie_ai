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
import jakarta.validation.constraints.NotNull;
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
    title = "Sends a Chat Completion request using Web Search.",
    description = "This task uses the web search function within the Chat Completion API to enhance the chat response."
)
@Plugin(
    examples = {
        @io.kestra.core.models.annotations.Example(
            title = "Description",
            code = { "model: \"model\"" }
        )
    }
)

public class ChatWebSearch extends Task implements RunnableTask<ChatWebSearch.Output> {

    @NotNull
    private Property<String> apiKey;

    @Schema(
        title = "Language Model to use",
        description = "Language Model to use."
    )
    @NotNull
    private Property<String> model;

    @NotNull
    private Property<String> input;

    private Property<String> instruction;

    private Enums.SearchContextSize searchContextSize;

    private Property<String> urlWhitelist;

    private Property<String> urlBlacklist;

    private Property<String> countryCode;

    private Property<String> language;

    @Override
    public ChatWebSearch.Output run(RunContext runContext) throws Exception {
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

        if (searchContextSize != null) {
            ArrayNode options = root.putArray("web_search_options");
            ObjectNode context = options.addObject();
            context.put("search_context_size", searchContextSize.toString()); }
        if (urlWhitelist != null) { root.put("search_whitelist", String.valueOf(urlWhitelist)); }
        if (urlBlacklist != null) { root.put("search_blacklist", String.valueOf(urlBlacklist)); }
        if (countryCode != null) { root.put("search_geo", String.valueOf(countryCode)); }
        if (language != null) { root.put("search_lang", String.valueOf(language)); }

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

        return ChatWebSearch.Output.builder()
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
