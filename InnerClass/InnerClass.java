package InnerClass;
/*
 * 
 *  A class inside another class 
 */
class A {

    void show() {
        System.out.println("show method");
    }

    static class B {   // if it is static 
         void show1() {
            System.out.println("show1 method");
        }
    }

     
}
class InnerClass {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();

       // A.B obj1 = obj.new B();      // we need object of 'A' to create object for 'B'.
        
       A.B obj1 = new A.B();        // if the class is static we use this method
        obj1.show1();
    }
}
