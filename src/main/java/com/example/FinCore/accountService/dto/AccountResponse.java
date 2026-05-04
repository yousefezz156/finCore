package com.example.FinCore.accountService.dto;

import com.example.FinCore.accountService.model.AccountStatus;
import com.example.FinCore.accountService.model.AccountType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter
@Setter
public class AccountResponse {
     int accountId;
     String firstName;
     String lastName;
     String email;
     String phoneNumber;
     String country;
     String accountNumber;
     AccountType accountType;
     AccountStatus status;
     BigDecimal balance;
     String currency;

}
