package com.example.FinCore.accountauth.controller;

import com.example.FinCore.accountauth.service.AccountRegService;
import com.example.FinCore.accountauth.model.AccountRegistration;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AccountRegController {
    private final AccountRegService accountRegService;

    @PostMapping("/signup")
    public ResponseEntity<AccountRegistration> accReg(@RequestBody AccountRegistration accountRegistration){
        return new ResponseEntity<>(accountRegService.accReg(accountRegistration), HttpStatus.CREATED);
    }
}
