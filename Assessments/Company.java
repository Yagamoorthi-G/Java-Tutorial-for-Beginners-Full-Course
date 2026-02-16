package DA;
abstract class Order { 
    String orderId; 
    double orderValue; 
    Order(String orderId, double orderValue) { 
        this.orderId = orderId; 
        this.orderValue = orderValue; 
    } 
    abstract double calculateShipping(); 
    void displayOrder() { 
        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Order Value: " + orderValue);
        double value = calculateShipping();
        System.out.println("Shipping Charge " + String.format("%.2f", value));
    } 
} 
class DomesticOrder extends Order { 
    DomesticOrder(String orderId, double orderValue) { 
        super(orderId, orderValue); 
    } 
 
    @Override 
    double calculateShipping() { 
        return orderValue * 0.05; 
    } 
} 
class InternationalOrder extends Order { 
    InternationalOrder(String orderId, double orderValue) { 
        super(orderId, orderValue); 
    } 
 
    @Override 
    double calculateShipping() { 
        return orderValue * 0.15;  
    } 
} 
class Company {
    public static void main(String[] args) { 
        Order[] orders = new Order[4]; 
 
        orders[0] = new DomesticOrder("D101", 1990.0); 
        orders[1] = new InternationalOrder("I202", 6999.0); 
        orders[2] = new DomesticOrder("D303", 2999.0); 
        orders[3] = new InternationalOrder("I404", 9999.0); 
 
        System.out.println("\nShipping Charges"); 
        for (Order order : orders) { 
            order.displayOrder(); 
        } 
    }
}
