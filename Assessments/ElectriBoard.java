package DA;
import java.util.Scanner;

class ElectricityBill { 
    String customerName; 
    int unitsConsumed; 
    double billAmount; 
    void calculateBill(int units) { 
        unitsConsumed = units; 
        billAmount = units * 5;  
    } 
    void calculateBill(int units, double taxPercent) { 
        unitsConsumed = units; 
        billAmount = (units * 5) + (units * 5 * taxPercent / 100); 
    } 
    void displayBill() { 
        System.out.println("\nCustomer: " + customerName);
        System.out.println("Units: " + unitsConsumed);
        System.out.println("Bill Amount " + String.format("%.2f", billAmount));
    } 
} 
public class ElectriBoard {
      public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter number of customers: "); 
        int n=sc.nextInt(); 
        sc.nextLine();  
 
        ElectricityBill[] bills=new ElectricityBill[n]; 
        for (int i=0;i< n; i++) { 
            bills[i]=new ElectricityBill(); 
            System.out.print("enter customer name " + (i + 1) + ": "); 
            bills[i].customerName=sc.nextLine(); 
        } 
        for (int i = 0; i < n; i++) { 
            System.out.print("Enter units consumed " + bills[i].customerName + ": "); 
            int units=sc.nextInt(); 
            if (i<n/2) {  
                bills[i].calculateBill(units); 
            } else {  
                System.out.print("Enter tax percentage " + bills[i].customerName  + ": "); 
                double tax = sc.nextDouble(); 
                bills[i].calculateBill(units, tax); 
            } 
        } 
        System.out.println("\nElectricity Bill"); 
        for (ElectricityBill bill : bills) { 
            bill.displayBill(); 
        } 
        sc.close();
    }
}
