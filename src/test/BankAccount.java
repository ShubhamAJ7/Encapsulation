package test;

public class BankAccount {
	private double balance;

	public double getBalance() {
		return balance;
	}

	public String deposit(double amount) {
		if(amount<=0) {
			return "Deposit amount must be greater than 0";
		}
		else {
		this.balance += amount;
		return "Amount of rs "+amount+" credited successfully. Final Banace : "+balance;
		}
	}
	public String withraw(double amount) {
		if(amount<=0) {
			return "Deposit amount must be greater than 0";
		}else if(this.balance<amount){
			return "You cannoy withdraw more than your balance";
		}
		else {
		this.balance -= amount;
		return "Amount of rs "+amount+" debited successfully. Final Banace : "+balance;
		}
	}
	

}
