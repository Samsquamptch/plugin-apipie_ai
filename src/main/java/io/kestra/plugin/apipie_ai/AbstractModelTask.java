package io.kestra.plugin.apipie_ai;

import io.kestra.core.models.property.Property;
import io.swagger.v3.oas.annotations.Hidden;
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
@Hidden
public abstract class AbstractModelTask extends AbstractBaseTask {

    @NotNull
    protected Property<String> model;

    @NotNull
    protected Property<String> input;
}
