package Constructor;

/*
 *      Constructor which have no parameter is called Default Constructor
 * 
 *         create object with specifing the values , or without values
 * 
 */
class Car {
    String name;
    int price;

    public Car() {
        System.out.println("DefaultConstructor");
        name = "yaga";
        price = 12345;  
    }

}

class Defaultconstructor {
    public static void main(String[] args) {
        Car obj = new Car();
        System.out.println(obj.name + " : " + obj.price);
    }
}