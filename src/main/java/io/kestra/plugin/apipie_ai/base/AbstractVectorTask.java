package io.kestra.plugin.apipie_ai.base;

import io.kestra.core.models.property.Property;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.constraints.NotBlank;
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
public abstract class AbstractVectorTask extends AbstractBaseTask {

    @NotBlank
    protected Property<String> collectionName;

}
