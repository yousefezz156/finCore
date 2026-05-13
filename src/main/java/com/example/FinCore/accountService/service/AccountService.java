package com.example.FinCore.accountService.service;

import com.example.FinCore.accountService.dto.AccountResponse;
import com.example.FinCore.accountService.dto.CreateAccountRequest;
import com.example.FinCore.accountService.model.AccountStatus;
import com.example.FinCore.accountService.repo.AccountRepo;
import com.example.FinCore.accountService.model.Account;
import com.example.FinCore.accountService.model.AccountType;
import jakarta.persistence.PrePersist;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class AccountService implements UserDetailsService {

 private final AccountRepo accountRepo;


    public void assignRandomBalance(Account acc){
        double balance = ThreadLocalRandom.current().nextDouble(1000, 100001);

        acc.setBalance(BigDecimal.valueOf(balance));
    }

    public void assignRandomAccNumber(Account acc){
         long balance = ThreadLocalRandom.current().nextLong(1000000000000000L, 2000000000000001L);

        acc.setAccountNumber(String.valueOf(balance));
    }
    public void assignRandomAccountType(Account acc){
        AccountType type[] = AccountType.values();
        AccountType randomAccType = type[ThreadLocalRandom.current().nextInt(type.length)];

        acc.setAccountType(randomAccType);
    }

    public void assignRandomAccountStatus(Account acc){
        AccountStatus status[] = AccountStatus.values();
        AccountStatus randomAccType = status[ThreadLocalRandom.current().nextInt(status.length)];

        acc.setStatus(randomAccType);
    }



    public Account register(CreateAccountRequest request){

        Account acc = new Account();
        acc.setFirstName(request.getFirst_name());
        acc.setLastName(request.getLast_name());
        acc.setEmail(request.getEmail());
        acc.setCountry(request.getCountry());
        acc.setDateOfBirth(request.getDateOfBirth());
        acc.setPhoneNumber(request.getPhoneNumber());



        assignRandomBalance(acc);
        assignRandomAccountType(acc);
        assignRandomAccNumber(acc);
        assignRandomAccountStatus(acc);


        return accountRepo.save(acc);
    }

    public AccountResponse getAccount(int id){
        AccountResponse response = new AccountResponse();
        Account acc = accountRepo.findById(id).get();

        response.setAccountId(acc.getAccountId());
        response.setAccountNumber(acc.getAccountNumber());
        response.setCountry(acc.getCountry());
        response.setAccountType(acc.getAccountType());
        response.setEmail(acc.getEmail());
        response.setBalance(acc.getBalance());
        response.setCurrency(acc.getCurrency());
        response.setStatus(acc.getStatus());
        response.setFirstName(acc.getFirstName());
        response.setLastName(acc.getLastName());
        response.setPhoneNumber(acc.getPhoneNumber());


        return response;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       // Returning null here will cause errors later.
        // Throw an exception or return a temporary User object.
        throw new UsernameNotFoundException("User not found: " + username);
    }
}
