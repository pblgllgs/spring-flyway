package com.pblgllgs.flyway.exceptions;

import com.pblgllgs.flyway.dto.ApiResponse;
import com.pblgllgs.flyway.dto.ResponseBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Objects;

/**
 * @author pblgl
 * Created on 08-11-2023
 */
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalHandlerValidations {

    private final ResponseBuilder responseBuilder;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<ApiResponse> processValidationError(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        BindingResult result = ex.getBindingResult();
        return responseBuilder.buildResponse(
                HttpStatus.CONFLICT.value(),
                "Error en la validación de los datos",
                processFieldErrors(result.getFieldErrors())
        );
    }

    private ErrorDTO processFieldErrors(List<FieldError> errors) {
        ErrorDTO dto = new ErrorDTO();
        errors.forEach(error -> dto.add(
                error.getObjectName(),
                error.getField(),
                error.getCode(),
                error.getDefaultMessage()
        ));
        return dto;
    }
}
