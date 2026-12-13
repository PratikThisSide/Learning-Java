package com.bank.util;

public final class AccountRules {
    private AccountRules() {
    }

    public static int requireAccountNumber(int accountNumber) {
        if (accountNumber <= 0) {
            throw new IllegalArgumentException("Account number must be positive");
        }
        return accountNumber;
    }

    public static String requireName(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Name is required");
        }
        String name = value.trim();
        if (name.isEmpty() || name.length() > 20) {
            throw new IllegalArgumentException("Name must contain 1 to 20 characters");
        }
        return name;
    }

    public static double requireBalance(double balance) {
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Balance must be a finite, non-negative number");
        }
        return balance;
    }
}
