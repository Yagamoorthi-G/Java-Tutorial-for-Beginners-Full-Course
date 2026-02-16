package DA;

interface GPS { 
    void trackLocation(); 
} 
abstract class Ride { 
    double distance; 
    Ride(double distance) { 
        this.distance = distance; 
    } 
    abstract double calculateFare();  
} 
class CarRide extends Ride implements GPS { 
    CarRide(double distance) { 
        super(distance); 
    } 
    @Override 
    public double calculateFare() { 
        return distance * 20; 
    } 
    @Override 
    public void trackLocation() { 
        System.out.println("Tracking Car Ride via GPS"); 
    } 
} 
     
class BikeRide extends Ride implements GPS { 
    BikeRide(double distance) { 
        super(distance); 
    }    
    @Override 
    public double calculateFare() { 
        return distance*10;  
    } 
    @Override 
    public void trackLocation() { 
        System.out.println("Tracking Bike Ride via GPS"); 
    } 
}
public class AppRide {
    public static void main(String[] args) { 
        Ride[] rides = new Ride[4]; 
        rides[0] = new CarRide(60); 
        rides[1] = new BikeRide(10); 
        rides[2] = new CarRide(140); 
        rides[3] = new BikeRide(45); 
 
        System.out.println("Ride Details:"); 
        for (Ride r : rides) { 
            GPS gps=(GPS) r; 
            gps.trackLocation(); 
            System.out.println("Distance: " + r.distance);
            double fare = r.calculateFare();
            System.out.println("Fare: " + String.format("%.2f", fare));
        } 
    } 
}
