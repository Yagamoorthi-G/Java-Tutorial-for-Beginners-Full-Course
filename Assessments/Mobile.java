package DA;

import java.util.Scanner; 
 
class MobileAccount { 
    public String mobileNumber; 
    public String operatorName; 
    public double balance; 
    public void readDetails() { 
        @SuppressWarnings("resource")
        Scanner sc =new Scanner(System.in); 
        System.out.print("Enter Mobile Number: "); 
        mobileNumber=sc.nextLine(); 
 
        if (mobileNumber.length()!=10 || !mobileNumber.matches("\\d+")) { 
            System.out.println("Invalid mobile number!"); 
            return; 
        } 
        System.out.print("Enter Operator Name: "); 
        operatorName=sc.nextLine(); 
        System.out.print("Enter Current Balance: "); 
        balance=sc.nextDouble(); 
    } 
    public void recharge(double amount) { 
        if (amount<=0) { 
            System.out.println("Invalid recharge amount"); 
        } else { 
            balance+=amount; 
        } 
    } 
    public void displayDetails() { 
        System.out.println("\nMobile Number: " + mobileNumber);
        System.out.println("Operator Name: " + operatorName);
        System.out.println("Current Balaance: " + String.format("%.2f", balance)); 
    } 
} 
 
public class Mobile { 
    public static void main(String[] args) { 
        Scanner sc=new Scanner(System.in); 
        MobileAccount account=new MobileAccount(); 
        account.readDetails(); 

        System.out.print("Enter Recharge Amount:"); 
        double amount=sc.nextDouble(); 

        account.recharge(amount); 
        account.displayDetails(); 

        sc.close();
    }
}