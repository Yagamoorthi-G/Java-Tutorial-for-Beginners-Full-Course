package Constructor;
/*
 * 
 * 
 */
class Car {
    String name;
    int price;

    public Car(String n, int p) {
        System.out.println("Parameterized Constructor");
        name = n;
        price = p;
    }

}
public class ParameterizedConstructor {
    public static void main(String [] args) {
       Car obj = new Car("Bugatti",1299);
       System.out.println(obj.name + ":" + obj.price);
        
    }
}
