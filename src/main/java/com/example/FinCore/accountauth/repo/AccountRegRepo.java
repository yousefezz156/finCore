package com.example.FinCore.accountauth.repo;

import com.example.FinCore.accountauth.model.AccountRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRegRepo extends JpaRepository<AccountRegistration, Integer> {
}
