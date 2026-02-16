package DA;

class BankAccount { 
    String accountNo; 
    double balance; 
    BankAccount(String accountNo, double balance) { 
        this.accountNo = accountNo; 
        this.balance = balance; 
    } 
    double calculateInterest() { 
        return 0;  
    } 
    void displayAccount(String accountType) { 
        System.out.println("Account Type: " + accountType);
        System.out.println("Account Number: " + accountNo);
        System.out.println("Balance: " + String.format("%.2f", balance));
        double interest = calculateInterest();
        System.out.println("Interest: " + String.format("%.2f", interest) + "\n");
    } 
} 
class SavingsAccount extends BankAccount { 
    SavingsAccount(String accountNo, double balance) { 
        super(accountNo, balance); 
    } 
    @Override 
    double calculateInterest() { 
        return balance * 0.04;  
    } 
} 
class CurrentAccount extends BankAccount { 
    CurrentAccount(String accountNo, double balance) { 
        super(accountNo, balance); 
    } 
    @Override 
    double calculateInterest() { 
        return balance * 0.02; 
    } 
} 

class Bank {
    public static void main(String[] args) { 
        BankAccount[] accounts=new BankAccount[4]; 
        accounts[0] = new SavingsAccount("SA1122", 5000); 
        accounts[1] = new CurrentAccount("CA3344", 20000); 
        accounts[2] = new SavingsAccount("SA5566", 15000); 
        accounts[3] = new CurrentAccount("CA7788", 20000); 
 
        System.out.println("Bank Accounts & Interest"); 
        for (BankAccount acc : accounts) { 
            String type;
            if (acc instanceof SavingsAccount) {
                type = "Savings";
            } else {
                type = "Current";
            } 
            acc.displayAccount(type); 
        } 
    } 
}
