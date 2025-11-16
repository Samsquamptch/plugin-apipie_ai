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
public class GenerateImageTest {
    @Inject
    private RunContextFactory runContextFactory;

    @Test
    void run() throws Exception {
        RunContext runContext = runContextFactory.of();

        String API_KEY = System.getenv("API_KEY");

        GenerateImage task = GenerateImage.builder()
            .model(Property.ofValue("flux-1-dev"))
            .input(Property.ofValue("A Moose wearing Sunglasses"))
            .apiKey(Property.ofValue(API_KEY))
            .build();

        GenerateImage.Output runOutput = task.run(runContext);

        System.out.println(runOutput);

        assertThat(runOutput.getData(), notNullValue());
    }
}
