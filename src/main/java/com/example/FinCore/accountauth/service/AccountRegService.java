package com.example.FinCore.accountauth.service;

import com.example.FinCore.accountauth.model.AccountRegistration;
import com.example.FinCore.accountauth.repo.AccountRegRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AccountRegService {

    private final AccountRegRepo accountRegRepo;
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AccountRegistration accReg(AccountRegistration accountRegistration){
        accountRegistration.setCreated_at(LocalDateTime.now());
        accountRegistration.setPassword(encoder.encode(accountRegistration.getPassword()));

        return accountRegRepo.save(accountRegistration);
    }

}
