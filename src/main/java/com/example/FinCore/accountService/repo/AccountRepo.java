package com.example.FinCore.accountService.repo;

import com.example.FinCore.accountService.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepo extends JpaRepository<Account,Integer> {

}
