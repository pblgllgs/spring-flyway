package com.pblgllgs.flyway.exceptions;

public record FieldErrorDTO(String objectName, String field, String annotation, String message ) {
}