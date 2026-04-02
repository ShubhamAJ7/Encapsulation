package test;

public class Main {
	
	public static void main(String args[]) {
		 BankAccount bankAccount = new BankAccount();
		 System.out.println(bankAccount.deposit(-1d));
		 System.out.println(bankAccount.deposit(0));
		 System.out.println(bankAccount.deposit(1d));
		 System.out.println(bankAccount.withraw(-1d));
		 System.out.println(bankAccount.withraw(0));
		 System.out.println(bankAccount.withraw(500d));
		 System.out.println(bankAccount.withraw(0.50));


	}

}
