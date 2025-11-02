package com.pblgllgs.flyway.controllers;

import com.pblgllgs.flyway.dto.ApiResponse;
import com.pblgllgs.flyway.models.Greeting;
import com.pblgllgs.flyway.services.GreetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * @author pblgl
 * Created on 08-11-2023
 */

@RestController
@RequestMapping("/api/v1/greetings")
@RequiredArgsConstructor
@Validated
public class GreetingController {

    private final GreetingService service;

    @PostMapping
    public ResponseEntity<ApiResponse> postGreeting(@Valid @RequestBody Greeting greeting) {
        return service.saveGreeting(greeting);
    }
}
