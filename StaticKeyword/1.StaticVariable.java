package StaticKeyword;

/*
 *  static variable 
 *      can accessd by both classname and objectname of the same class
 *      shared by different objects, for refer we can use classname
 * 
 */
class Mobile {
    // inside class instance variable //inside method local variable
    String brand;
    int price;
    static String network;

    public void display() {
        System.out.println(brand + " : " + price + " : " + network);
    }

}

class StaticVariable {
    @SuppressWarnings("static-access")
    public static void main(String[] args) {

        Mobile obj1 = new Mobile();
        obj1.brand = "Samsung";
        obj1.price = 15000;
        obj1.network = "Smartphone"; // using objectname

        Mobile obj2 = new Mobile();
        obj2.brand = "Realme ";
        obj2.price = 17000;
        
        Mobile.network = "Smartphone"; // using classname


        obj1.display();
        obj2.display();
    }
}