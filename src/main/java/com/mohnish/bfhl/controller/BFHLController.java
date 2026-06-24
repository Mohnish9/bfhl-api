package com.mohnish.bfhl.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mohnish.bfhl.dto.BFHLRequest;
import com.mohnish.bfhl.dto.BFHLResponse;
import com.mohnish.bfhl.service.BFHLService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BFHLController {

    private final BFHLService bfhlService;

    public BFHLController(BFHLService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping
    public ResponseEntity<BFHLResponse> processData(
            @RequestBody BFHLRequest request) {

        return ResponseEntity.ok(
                bfhlService.processData(request)
        );
    }
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}