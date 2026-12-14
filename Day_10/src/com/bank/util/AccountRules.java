package com.bank.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class AccountRules {
    private static final BigDecimal MAX_BALANCE = new BigDecimal("9999999999999.99");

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

    public static BigDecimal requireBalance(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Balance is required");
        }
        try {
            return requireBalance(new BigDecimal(value.trim()));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Balance must be a valid amount", ex);
        }
    }

    public static BigDecimal requireBalance(BigDecimal balance) {
        if (balance == null) {
            throw new IllegalArgumentException("Balance is required");
        }
        try {
            BigDecimal amount = balance.setScale(2, RoundingMode.UNNECESSARY);
            if (amount.signum() < 0 || amount.compareTo(MAX_BALANCE) > 0) {
                throw new IllegalArgumentException("Balance must be between 0.00 and 9999999999999.99");
            }
            return amount;
        } catch (ArithmeticException ex) {
            throw new IllegalArgumentException("Balance must have at most two decimal places", ex);
        }
    }
}
