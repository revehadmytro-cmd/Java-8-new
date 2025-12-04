package com.example.validation;

import java.util.Collections;
import java.util.List;
import java.util.StringJoiner;

public class InvalidDataException extends Exception {

    private final List<String> errors;

    public InvalidDataException(List<String> errors) {
        super(buildMessage(errors));
        this.errors = List.copyOf(errors);
    }

    private static String buildMessage(List<String> errors) {
        StringJoiner joiner = new StringJoiner("; ");
        for (String e : errors) {
            joiner.add(e);
        }
        return joiner.toString();
    }

    public List<String> getErrors() {
        return Collections.unmodifiableList(errors);
    }
}
