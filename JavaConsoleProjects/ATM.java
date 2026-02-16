package JavaConsoleProjects;

import java.util.Scanner;

class BankAccount {
    String accNO;
    String name;
    int bal;
    
    public BankAccount(String accNO, String name, int bal) {
        this.accNO = accNO;
        this.name = name;
        this.bal = bal;
    }
    public void Deposit(int Amount) {
        if(Amount > 0) {
            bal += Amount;
            System.out.println("Deposit Success");
        }
        else {
            System.out.println("Invalid Cash");
        }
        
    }
    public void Withdraw(int wAmount) {
        if(bal >= wAmount && wAmount > 0) {
            bal = bal - wAmount;
            System.out.println("Withdraw Success");
            
        }
        else {
            System.out.println("Insufficient Cash");
        }
    }
    public int CurrentBal() {
        return bal;
    }
    
}




public class ATM
{
	public static void main(String[] args) {
		Scanner get = new Scanner(System.in);
		
		System.out.println("Welcome to Banking System \n");
		System.out.print("Enter the account number: ");
		String accNO = get.nextLine();
		System.out.print("Enter your name: ");
		String name = get.nextLine();
		System.out.print("Enter the initial balance: ");
		int bal = get.nextInt();
		
		BankAccount bank = new BankAccount(accNO, name, bal);
		

        while(true) {
            System.out.println("\n1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Balance");
            System.out.println("4.Exit");
            System.out.print("Enter your choice: ");
            int choice = get.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("\nEnter Deposit Amount: ");
                    int dAmount = get.nextInt();
                    bank.Deposit(dAmount);
                    break;

                case 2:
                    System.out.print("\nEnter Withdraw Amount: ");
                    int wAmount = get.nextInt();
                    bank.Withdraw(wAmount);  
                    break;

                case 3:
                    System.out.println("\nCurrent Balance: " + bank.CurrentBal());
                    break;
                   
                case 4:
                    System.out.println("\nlogged out");
                    get.close();
                    return;
                
            
                default:
                    System.out.println("Invoid choice");
                    break;
            }
        }      
	}
}
