package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Bank;
import com.example.demo.repository.BankRepository;

@Service
public class BankService
{
    @Autowired
    private BankRepository repository;

    public Bank saveAccount(Bank bank)
    {
        return repository.save(bank);
    }

    public List<Bank> getAllAccounts()
    {
        return repository.findAll();
    }

    public Bank getAccountById(int accountNumber)
    {
        return repository.findById(accountNumber).orElse(null);
    }

    public String deleteAccount(int accountNumber)
    {
        repository.deleteById(accountNumber);

        return "Account Deleted Successfully";
    }
}