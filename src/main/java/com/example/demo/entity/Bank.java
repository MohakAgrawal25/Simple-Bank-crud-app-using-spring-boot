package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bank")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bank
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int accountNumber;

    @NotBlank(message = "Account Holder Name is required")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    @Column(nullable = false, length = 50)
    private String accountHolderName;

    @NotBlank(message = "Bank Name is required")
    @Size(min = 2, max = 50, message = "Bank Name must be between 2 and 50 characters")
    @Column(nullable = false, length = 50)
    private String bankName;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter valid email")
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NotBlank(message = "Branch is required")
    @Size(min = 2, max = 50, message = "Branch name must be between 2 and 50 characters")
    @Column(nullable = false, length = 50)
    private String branch;

    @NotNull(message = "Balance is required")
    @Positive(message = "Balance must be greater than 0")
    @Column(nullable = false)
    private double balance;
}