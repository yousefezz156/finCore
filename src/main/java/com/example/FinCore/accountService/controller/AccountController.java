package com.example.FinCore.accountService.controller;


import com.example.FinCore.accountService.dto.AccountResponse;
import com.example.FinCore.accountService.dto.CreateAccountRequest;
import com.example.FinCore.accountService.model.Account;
import com.example.FinCore.accountService.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;


    @PostMapping("/register")
    public ResponseEntity<Account> register(@RequestBody CreateAccountRequest acc) {
        return new ResponseEntity<>(accountService.register(acc), HttpStatus.CREATED);
    }

    @GetMapping("/account/{id}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable int id) {
        AccountResponse acc = accountService.getAccount(id);
        if (acc == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(acc, HttpStatus.OK);
    }
}
