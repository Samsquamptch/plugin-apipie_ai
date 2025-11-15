package io.kestra.plugin.apipie_ai;

import io.kestra.core.junit.annotations.KestraTest;
import io.kestra.core.runners.RunContext;
import io.kestra.core.runners.RunContextFactory;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.lessThan;

/**
 * This test will only test the main task, this allows you to send any input
 * parameters to your task and test the returning behaviour easily.
 */
@KestraTest
class ListChatModelsTest {
    @Inject
    private RunContextFactory runContextFactory;

    @Test
    void run() throws Exception {
        RunContext runContext = runContextFactory.of();

        ListChatModels task = ListChatModels.builder()
            .build();

        ListChatModels.Output runOutput = task.run(runContext);

        assertThat(runOutput.getData().size(), lessThan(1079));
    }
}
