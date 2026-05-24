package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Bank;
import com.example.demo.service.BankService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/bank")
public class BankController
{
    @Autowired
    private BankService service;

    @PostMapping
    public Bank saveAccount(@Valid @RequestBody Bank bank)
    {
        return service.saveAccount(bank);
    }

    @GetMapping
    public List<Bank> getAllAccounts()
    {
        return service.getAllAccounts();
    }

    @GetMapping("/{accountNumber}")
    public Bank getAccountById(@PathVariable int accountNumber)
    {
        return service.getAccountById(accountNumber);
    }

    @DeleteMapping("/{accountNumber}")
    public String deleteAccount(@PathVariable int accountNumber)
    {
        return service.deleteAccount(accountNumber);
    }
}