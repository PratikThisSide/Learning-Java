package com.bank.util;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class AccountRulesTest {
    @Test
    void requiresPositiveAccountNumbers() {
        assertEquals(101, AccountRules.requireAccountNumber(101));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireAccountNumber(0));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireAccountNumber(-3));
    }

    @Test
    void trimsNamesAndEnforcesTheDatabaseColumnLength() {
        assertEquals("Pratik", AccountRules.requireName(" Pratik "));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireName(" "));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireName(repeat('a', 21)));
    }

    @Test
    void parsesExactAmountsAndRejectsInvalidOrUnpersistableBalances() {
        assertEquals(new BigDecimal("0.00"), AccountRules.requireBalance("0"));
        assertEquals(new BigDecimal("250.50"), AccountRules.requireBalance("250.50"));
        assertEquals(new BigDecimal("0.10"), AccountRules.requireBalance("0.10"));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireBalance("-1.00"));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireBalance("1.001"));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireBalance("10000000000000.00"));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireBalance("not-money"));
    }

    private String repeat(char value, int count) {
        char[] chars = new char[count];
        java.util.Arrays.fill(chars, value);
        return new String(chars);
    }
}
