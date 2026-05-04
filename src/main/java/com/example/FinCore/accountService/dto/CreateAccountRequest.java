package com.example.FinCore.accountService.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreateAccountRequest {
    String first_name;
    String last_name;
    String email;
    String phoneNumber;
    LocalDate dateOfBirth;
    String country;


}
