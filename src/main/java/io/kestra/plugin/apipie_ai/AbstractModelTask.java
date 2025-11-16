package io.kestra.plugin.apipie_ai;

import io.kestra.core.models.property.Property;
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
public class AbstractModelTask extends AbstractBaseTask {

    @NotNull
    protected Property<String> model;

    @NotNull
    protected Property<String> input;
}
