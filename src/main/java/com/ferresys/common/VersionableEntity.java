package com.ferresys.common;

import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public abstract class VersionableEntity extends BaseEntity{
    @Version
    private Long version;
}
