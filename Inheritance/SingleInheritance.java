package Inheritance;
/*
 *
 *         SINGLE : 
 *              when a class inherits another class 
 * 
 *              Base class -> Derived class
 *                
 *      SYNTAXX :
 *              class A{}
 *              class B extends A{}
 *              class Main {}
 *                
 *  
 */
class Base {
    void display() {
        System.out.println("Base class A");
    }
}
class Derived extends Base {
    void display1() {
        System.out.println("Derived class B");
    }
}
class SingleInheritance {
    public static void main(String[] args) {
        Derived obj = new Derived();
        obj.display();
        obj.display1();
        
    }    
}
