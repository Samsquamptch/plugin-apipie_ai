package io.kestra.plugin.apipie_ai;

import io.kestra.core.junit.annotations.KestraTest;
import io.kestra.core.models.property.Property;
import io.kestra.core.runners.RunContext;
import io.kestra.core.runners.RunContextFactory;
import jakarta.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

/**
 * This test will only test the main task, this allow you to send any input
 * parameters to your task and test the returning behaviour easily.
 */
@KestraTest
class ChatCompletionTest {
    @Inject
    private RunContextFactory runContextFactory;

    @Test
    void run() throws Exception {
        RunContext runContext = runContextFactory.of();

        String API_KEY = System.getenv("API_KEY");

        ChatCompletion task = ChatCompletion.builder()
            .model(Property.ofValue("gpt-3.5-turbo"))
            .input(Property.ofValue("Why is the sky blue?"))
            .apiKey(Property.ofValue(API_KEY))
            .build();

        ChatCompletion.Output runOutput = task.run(runContext);

        assertThat(runOutput.getData(), notNullValue());
    }
}
