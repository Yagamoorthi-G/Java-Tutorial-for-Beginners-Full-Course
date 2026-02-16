package DA;

interface Payment { 
    void processPayment(double amount); 
} 
class CreditCardPayment implements Payment { 
    @Override 
    public void processPayment(double amount) { 
        System.out.println("Payment Mode - Credit Card: " + String.format("%.2f", amount) + "\n"); 
    } 
} 
class UPIPayment implements Payment { 
    @Override 
    public void processPayment(double amount) { 
        System.out.printf("Payment Mode - UPI: " + String.format("%.2f", amount) + "\n"); 
    } 
} 

public class Ecommerce {
    public static void main(String[] args) { 
        Payment[] payments = new Payment[4]; 
 
        payments[0] = new CreditCardPayment(); 
        payments[1] = new UPIPayment(); 
        payments[2] = new CreditCardPayment(); 
        payments[3] = new UPIPayment(); 
 
        double[] amounts = {1999, 699, 3399, 899}; 
        System.out.println("Processing Payment: "); 
        for (int i=0; i<payments.length; i++) { 
            payments[i].processPayment(amounts[i]); 
        } 
    } 
}
