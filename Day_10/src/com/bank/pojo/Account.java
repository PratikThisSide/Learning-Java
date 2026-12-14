package com.bank.pojo;

import java.math.BigDecimal;

public class Account {

	private int accNo;
	private String name;
	private BigDecimal balance;

	public Account() {
	}

	public Account(int accNo, String name, BigDecimal balance) {

		this.accNo = accNo;
		this.name = name;
		this.balance = balance;
	}

	public int getAccNo() {
		return accNo;
	}

	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}
}
