package io.kestra.plugin.apipie_ai;

import lombok.AllArgsConstructor;
import lombok.Getter;

public class Enums {
    public enum ReasoningEffort {
        LOW,
        MEDIUM,
        HIGH
    }

    @Getter
    @AllArgsConstructor
    public enum SearchContextSize {
        LOW("low"),
        MEDIUM("medium"),
        HIGH("high");

        private final String value;
    }
}
