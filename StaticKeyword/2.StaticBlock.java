package StaticKeyword;

/*
 *      StaticBlock 
 *              can be called only once
 *              cannot directly access static block
 *              we can initialize static variable inside constructor instead we used static block
 *              call or invoked only once
 *              
 *              when class loading happens it first calls static block , then it call constructor
 *             
 *      syntax: 
 *             static {
 *                  //code to be executed
 *              }
 */
class Mobile {
    String brand;
    int price;
    static String network;

    public Mobile() { // it is constructor
        brand = "";
        price = 300;
        System.out.println("CONSTRUCTOR BLOCK");
    }

    static {
        network = "5G";
        System.out.println("STATIC BLOCK");
    }

   

    public void display() {
        System.out.println(brand + " : " + price + " : " + network);
    }
}

class StaticBlock {
    public static void main(String[] args) {

        Mobile obj = new Mobile();
        obj.brand = "Samsung";
        obj.price = 15000;
        Mobile.network = "4G";

        

    }
}

//Class.forName(classname) - it is a method that load the class and to execute the class