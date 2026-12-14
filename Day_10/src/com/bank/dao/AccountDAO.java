package com.bank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.bank.pojo.Account;
import com.bank.util.AccountRules;
import com.bank.util.ConnectionUtil;

public class AccountDAO {
    public void insert(Account account) {
        AccountRules.requireAccountNumber(account.getAccNo());
        AccountRules.requireName(account.getName());
        BigDecimal balance = AccountRules.requireBalance(account.getBalance());
        String sql = "INSERT INTO account (acc_no, name, balance) VALUES (?, ?, ?)";
        try (Connection connection = ConnectionUtil.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, account.getAccNo());
            statement.setString(2, account.getName().trim());
            statement.setBigDecimal(3, balance);
            if (statement.executeUpdate() == 1) {
                System.out.println("Account created");
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to create account", ex);
        }
    }

    public Account view(int accountNumber) {
        AccountRules.requireAccountNumber(accountNumber);
        String sql = "SELECT acc_no, name, balance FROM account WHERE acc_no = ?";
        try (Connection connection = ConnectionUtil.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, accountNumber);
            try (ResultSet results = statement.executeQuery()) {
                if (!results.next()) {
                    System.out.println("Account not found");
                    return null;
                }
                Account account = readAccount(results);
                printAccount(account);
                return account;
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to read account", ex);
        }
    }

    public List<Account> viewAll() {
        String sql = "SELECT acc_no, name, balance FROM account ORDER BY acc_no";
        List<Account> accounts = new ArrayList<>();
        try (Connection connection = ConnectionUtil.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Account account = readAccount(results);
                accounts.add(account);
                printAccount(account);
            }
            return accounts;
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to list accounts", ex);
        }
    }

    public boolean update(int accountNumber, BigDecimal balance) {
        AccountRules.requireAccountNumber(accountNumber);
        BigDecimal validatedBalance = AccountRules.requireBalance(balance);
        String sql = "UPDATE account SET balance = ? WHERE acc_no = ?";
        try (Connection connection = ConnectionUtil.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBigDecimal(1, validatedBalance);
            statement.setInt(2, accountNumber);
            boolean updated = statement.executeUpdate() == 1;
            System.out.println(updated ? "Account updated" : "Account not found");
            return updated;
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to update account", ex);
        }
    }

    public boolean delete(int accountNumber) {
        AccountRules.requireAccountNumber(accountNumber);
        String sql = "DELETE FROM account WHERE acc_no = ?";
        try (Connection connection = ConnectionUtil.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, accountNumber);
            boolean deleted = statement.executeUpdate() == 1;
            System.out.println(deleted ? "Account deleted" : "Account not found");
            return deleted;
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to delete account", ex);
        }
    }

    private Account readAccount(ResultSet result) throws SQLException {
        return new Account(result.getInt("acc_no"), result.getString("name"), result.getBigDecimal("balance"));
    }

    private void printAccount(Account account) {
        System.out.printf("%d %s %s%n", account.getAccNo(), account.getName(), account.getBalance().toPlainString());
    }
}
