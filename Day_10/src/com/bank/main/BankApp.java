package com.bank.main;

import java.math.BigDecimal;
import java.util.Scanner;
import java.util.NoSuchElementException;

import com.bank.dao.AccountDAO;
import com.bank.pojo.Account;
import com.bank.util.AccountRules;

public class BankApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();
        int choice;

        do {
            System.out.println("\n----- BANK MENU -----");
            System.out.println("1. Create Account");
            System.out.println("2. View");
            System.out.println("3. View All");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("6. Exit");
            if (!scanner.hasNext()) {
                choice = 6;
                break;
            }
            choice = readInt(scanner, "Enter Choice: ");

            try {
                switch (choice) {
                    case 1:
                        int accountNumber = readInt(scanner, "Account No: ");
                        scanner.nextLine();
                        System.out.print("Name: ");
                        String name = scanner.nextLine();
                        BigDecimal balance = readBalance(scanner, "Balance: ");
                        dao.insert(new Account(accountNumber, name, balance));
                        break;
                    case 2:
                        dao.view(readInt(scanner, "Account No: "));
                        break;
                    case 3:
                        dao.viewAll();
                        break;
                    case 4:
                        int updateNumber = readInt(scanner, "Account No: ");
                        BigDecimal newBalance = readBalance(scanner, "New Balance: ");
                        dao.update(updateNumber, newBalance);
                        break;
                    case 5:
                        dao.delete(readInt(scanner, "Account No: "));
                        break;
                    case 6:
                        System.out.println("Thank you");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (NoSuchElementException ex) {
                System.out.println("Input ended");
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid input: " + ex.getMessage());
            } catch (IllegalStateException ex) {
                System.out.println("Database operation failed: " + ex.getMessage());
            }
        } while (choice != 6);

        scanner.close();
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNext()) throw new NoSuchElementException("Input ended");
            if (scanner.hasNextInt()) return scanner.nextInt();
            System.out.println("Enter a whole number");
            scanner.next();
        }
    }

    private static BigDecimal readBalance(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNext()) throw new NoSuchElementException("Input ended");
            String value = scanner.next();
            try {
                return AccountRules.requireBalance(value);
            } catch (IllegalArgumentException ex) {
                System.out.println("Enter a non-negative amount with at most two decimal places");
            }
        }
    }
}
