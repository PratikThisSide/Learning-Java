package com.bank.util;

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
    void rejectsNegativeAndNonFiniteBalances() {
        assertEquals(0, AccountRules.requireBalance(0));
        assertEquals(250.5, AccountRules.requireBalance(250.5));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireBalance(-1));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireBalance(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> AccountRules.requireBalance(Double.POSITIVE_INFINITY));
    }

    private String repeat(char value, int count) {
        char[] chars = new char[count];
        java.util.Arrays.fill(chars, value);
        return new String(chars);
    }
}
