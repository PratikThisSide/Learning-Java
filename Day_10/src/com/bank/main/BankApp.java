package com.bank.main;

import java.util.Scanner;

import com.bank.dao.AccountDAO;
import com.bank.pojo.Account;

public class BankApp {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		AccountDAO dao = new AccountDAO();

		int ch;

		do {

			System.out.println("\n----- BANK MENU -----");
			System.out.println("1. Create Account");
			System.out.println("2. View");
			System.out.println("3. View All");
			System.out.println("4. Update");
			System.out.println("5. Delete");
			System.out.println("6. Exit");

			System.out.print("Enter Choice : ");
			ch = sc.nextInt();

			switch(ch) {

			case 1:

				System.out.print("Account No : ");
				int accNo = sc.nextInt();

				sc.nextLine();

				System.out.print("Name : ");
				String name = sc.nextLine();

				System.out.print("Balance : ");
				double balance = sc.nextDouble();

				Account a =
						new Account(
								accNo,
								name,
								balance);

				dao.insert(a);

				break;

			case 2:

				System.out.print("Account No : ");

				dao.view(
						sc.nextInt());

				break;

			case 3:

				dao.viewAll();

				break;

			case 4:

				System.out.print("Account No : ");
				int no = sc.nextInt();

				System.out.print("New Balance : ");
				double bal = sc.nextDouble();

				dao.update(no, bal);

				break;

			case 5:

				System.out.print("Account No : ");

				dao.delete(
						sc.nextInt());

				break;

			case 6:

				System.out.println("Thank You");

				break;

			default:

				System.out.println(
						"Invalid Choice");
			}

		} while(ch != 6);

		sc.close();
	}
}