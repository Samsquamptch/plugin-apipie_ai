package io.kestra.plugin.apipie_ai;

import io.kestra.core.junit.annotations.KestraTest;
import io.kestra.core.models.property.Property;
import io.kestra.core.runners.RunContext;
import io.kestra.core.runners.RunContextFactory;
import io.kestra.plugin.apipie_ai.vectors.ListVectorIDsInCollection;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * This test will only test the main task, this allows you to send any input
 * parameters to your task and test the returning behaviour easily.
 */
@KestraTest
class ListVectorIDsInCollectionTest {
    @Inject
    private RunContextFactory runContextFactory;

    @Test
    void run() throws Exception {
        RunContext runContext = runContextFactory.of();

        String API_KEY = System.getenv("API_KEY");

        ListVectorIDsInCollection task = ListVectorIDsInCollection.builder()
            .collectionName(Property.ofValue("my-cool-collection"))
            .limit(Property.ofValue(100))
            .apiKey(Property.ofValue(API_KEY))
            .build();

        ListVectorIDsInCollection.Output runOutput = task.run(runContext);

        assertThat(runOutput.getData(), notNullValue());
        assertEquals(200, runOutput.getResponseCode());
    }
}