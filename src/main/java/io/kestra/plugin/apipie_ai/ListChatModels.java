package io.kestra.plugin.apipie_ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.kestra.core.models.annotations.Plugin;
import io.kestra.core.models.property.Property;
import io.kestra.core.models.tasks.RunnableTask;
import io.kestra.core.models.tasks.Task;
import io.kestra.core.runners.RunContext;
import io.kestra.plugin.core.http.Request;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.*;
import java.util.stream.StreamSupport;


@SuperBuilder
@ToString
@EqualsAndHashCode
@Getter
@NoArgsConstructor
@Schema(
    title = "Load models via the filter provided",
    description = "Filters model results for further tasks"
)
@Plugin(
    examples = {
        @io.kestra.core.models.annotations.Example(
            title = "Return LLM models",
            code = { "filter: \"type=llm\"" }
        )
    }
)
public class ListChatModels extends Task implements RunnableTask<ListChatModels.Output> {
    @Schema(
        title = "Filter used for finding models",
        description = "The filter is appended to the default model url. If left blank, all unique id models will be returned."
    )

    @Override
    public ListChatModels.Output run(RunContext runContext) throws Exception {
        String apiUrl = "https://apipie.ai/v1/models?type=llm";

        io.kestra.plugin.core.http.Request request = io.kestra.plugin.core.http.Request.builder()
            .uri(Property.ofValue(apiUrl))
            .method(Property.ofValue("GET"))
            .build();

        Request.Output response = request.run(runContext);

        ObjectMapper mapper = new ObjectMapper();
        String bodyString = response.getBody().toString();

        JsonNode root = mapper.readTree(bodyString);

        List<String> uniqueIds = StreamSupport.stream(root.get("data").spliterator(), false)
            .map(n -> n.get("id").asText())
            .distinct()
            .sorted(String::compareToIgnoreCase)
            .toList();

        return Output.builder()
            .data(uniqueIds)
            .build();
    }

    @Builder
    @Getter
    public static class Output implements io.kestra.core.models.tasks.Output {
        @Schema(
            title = "List of unique model IDs",
            description = "Unique IDs from API, same as model"
        )
        private final List<String> data;
    }

}
