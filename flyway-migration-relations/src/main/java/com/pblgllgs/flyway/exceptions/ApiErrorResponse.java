package com.pblgllgs.flyway.exceptions;

import lombok.Data;

import java.time.ZonedDateTime;

@Data
public class ApiErrorResponse {
    private String path;
    private String errorMessage;
    private Integer statusCode;
    private ZonedDateTime zonedDateTime;
}