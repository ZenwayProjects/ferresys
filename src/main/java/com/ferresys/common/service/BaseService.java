package com.ferresys.common.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface BaseService<I, O> {

    void create(final I request);

    void update(final UUID id, final I request);

    O findById(final UUID id);

    Page<O> findAll(Pageable pageable);

    void delete(final UUID id);
}
