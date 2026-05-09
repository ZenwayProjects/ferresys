package com.ferresys.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DuplicateCategoryException extends RuntimeException {

    public DuplicateCategoryException(final String name) {
        super("Category already exists: " + name);
    }
}
