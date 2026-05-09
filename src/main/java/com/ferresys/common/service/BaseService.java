package com.ferresys.common.service;

import java.util.List;
import java.util.UUID;

public interface BaseService<I,O> {

    void create(final I request);

    void update(final UUID id, final I request);

    O findById(final UUID id);

    List<O> findAll();

    void delete(final UUID id);
}
