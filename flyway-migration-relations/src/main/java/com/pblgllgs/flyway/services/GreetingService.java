package com.pblgllgs.flyway.services;

import com.pblgllgs.flyway.dto.ApiResponse;
import com.pblgllgs.flyway.dto.ResponseBuilder;
import com.pblgllgs.flyway.models.Greeting;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GreetingService {

    private final ResponseBuilder responseBuilder;

    public ResponseEntity<ApiResponse> saveGreeting(Greeting greeting) {
        Object greetingMsg = "Greeting message <<" +
                greeting.getMsg() +
                ">> from: " +
                greeting.getFrom().toUpperCase() +
                " to: " +
                greeting.getTo().toUpperCase();
        return responseBuilder.buildResponse(
                HttpStatus.OK.value(),
                "Greetings",
                greetingMsg
        );
    }
}
