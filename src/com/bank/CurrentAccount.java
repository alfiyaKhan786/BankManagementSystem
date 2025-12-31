package com.bank;

public class CurrentAccount extends BankAccount{
	public CurrentAccount(int accNo,String name,double balance) {
		super(accNo,name,balance);
	}
	@Override
	public void deposit(double amount) {
		balance+=amount;
		System.out.println("Amount Deposited Successfully");
	}
	@Override
	public void withdraw(double amount) {
		balance-=amount;
		System.out.println("AMount Withdrawn Successfully");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
