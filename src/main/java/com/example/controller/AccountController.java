package com.example.controller;

import com.example.dto.AccountDTO;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("accounts")
@Slf4j
public class AccountController {
    @PostMapping
    public ResponseEntity<?> create(@RequestBody @Valid AccountDTO accountDTO) {
        log.info("Create new account , username = " + accountDTO.getUsername());
//        log.warn("Create new account , username = " + accountDTO.getUsername());
//        log.error("Create new account , username = " + accountDTO.getUsername());
        return ResponseEntity.ok("Create Success");
    }
}
