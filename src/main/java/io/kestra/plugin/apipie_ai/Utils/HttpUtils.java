package io.kestra.plugin.apipie_ai.Utils;

import io.kestra.core.models.property.Property;
import lombok.NoArgsConstructor;

import java.util.Map;

@NoArgsConstructor
public final class HttpUtils {

    public static Property<Map<CharSequence, CharSequence>> formatHeader(String apiKey) {
        return Property.ofValue(Map.of(
            "Content-Type", "application/json",
            "Accept", "application/json",
            "Authorization", "Bearer " + apiKey
        ));
    }
}
