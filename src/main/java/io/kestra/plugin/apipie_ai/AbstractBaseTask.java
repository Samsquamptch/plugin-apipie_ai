package io.kestra.plugin.apipie_ai;

import io.kestra.core.models.property.Property;
import io.kestra.core.models.tasks.Task;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@ToString
@EqualsAndHashCode
@Getter
@NoArgsConstructor
public class AbstractBaseTask extends Task {
    @NotNull
    protected Property<String> apiKey;
}
