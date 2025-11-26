package io.kestra.plugin.apipie_ai;

import io.kestra.core.junit.annotations.KestraTest;
import io.kestra.core.models.property.Property;
import io.kestra.core.runners.RunContext;
import io.kestra.core.runners.RunContextFactory;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.notNullValue;

/**
 * This test will only test the main task, this allow you to send any input
 * parameters to your task and test the returning behaviour easily.
 */
@KestraTest
class TextToSpeechTest {
    @Inject
    private RunContextFactory runContextFactory;

    @Test
    void run() throws Exception {
        RunContext runContext = runContextFactory.of();

        String API_KEY = System.getenv("API_KEY");

        TextToSpeech task = TextToSpeech.builder()
            .model(Property.ofValue("eleven_multilingual_v2"))
            .provider(Property.ofValue("elevenlabs"))
            .voice(Property.ofValue("2EiwWnXFnvU5JabPnv8n"))
            .input(Property.ofValue("Why is the sky blue?"))
            .apiKey(Property.ofValue(API_KEY))
            .build();

        TextToSpeech.Output runOutput = task.run(runContext);

        assertThat(runOutput.getUri(), notNullValue());
    }
}
