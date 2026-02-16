package StaticKeyword;
/*
 *
 *      we can call static method with classname
 *      we can use static variable inside static method , 
 *      can't use non-static variable inside static method , but we can use object reference to make it possible 
 */
class Car {
    String model;
    int price;
    static String name;

    public void display() {
        System.out.println(model + " : " + price + " : " + name);
    }

    public static void show(Car obj) {      // object reference
        System.out.println("Static Method");
        System.out.println(obj.model + " : " + obj.price + " : " + name);   // object name/refer
    }
}
class StaticMethod {
    public static void main(String [] args) { 
        // if no 'static' main, we cant able to prepare it for execution, need to create object ofr main method
        // by making main method as static we prepare it for execution,
        // and we dont need to create object for main method
        Car obj = new Car();
        obj.model = "Ghost";
        obj.price = 29999;
        Car.name = "RR";

        //obj.display();
        Car.show(obj);     // making object reference for non-static variable to access in static method
        // using classname to call static method
    }
}
