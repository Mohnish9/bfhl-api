package com.mohnish.bfhl.exception;

import com.mohnish.bfhl.dto.BFHLResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Collections;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BFHLResponse> handleException(Exception ex) {

        BFHLResponse response = BFHLResponse.builder()
                .success(false)
                .user_id("mohnish_kaplish_07082005")
                .email("mohnish2155.be23@chitkara.edu.in")
                .roll_number("2310992155")
                .odd_numbers(Collections.emptyList())
                .even_numbers(Collections.emptyList())
                .alphabets(Collections.emptyList())
                .special_characters(Collections.emptyList())
                .sum("0")
                .concat_string("")
                .build();

        return ResponseEntity.badRequest().body(response);
    }
}