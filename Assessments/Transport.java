package DA;

class Vehicle { 
    void displayType() { 
        System.out.println("General Vehicle"); 
    } 
} 
class Bus extends Vehicle { 
    @Override 
    void displayType() { 
        System.out.println("Bus for public transport"); 
    } 
}
public class Transport {
    public static void main(String[] args) { 
        Vehicle[] vehicle = new Vehicle[4]; 
 
        vehicle[0]=new Vehicle(); 
        vehicle[1]=new Bus(); 
        vehicle[2]=new Vehicle(); 
        vehicle[3]=new Bus(); 

        for (Vehicle v : vehicle) { 
            v.displayType(); 
        } 
    }
}
