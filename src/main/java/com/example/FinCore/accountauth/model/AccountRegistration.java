package com.example.FinCore.accountauth.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
public class AccountRegistration {

    @Id
    int user_id;
    String email;
    String password;
    LocalDateTime created_at;
}
