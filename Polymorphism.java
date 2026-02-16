/*
 *  POLYMORPHISM :
 *          poly - many, morphism - behaviour, form
 *  
 * Types:
 *      1. compile time polymorphism - overloading (same methodname , different parameter)
 *      2. run time polymorphism - overriding (same methodname and parameter)
 * 
 */

class A{
    void run(){
        System.out.println("I'm run from class A");
    }
    void walk(){
        System.out.println("I'm walk from class A");
    }
}

class B extends A{
    void jog(){
        super.run();
        walk();
        System.out.println("I'm jog from class B");
    }
    void walk(){
        System.out.println("I'm walk from class B");
    }
    

}
public class Polymorphism {
    public static void main(String [] args) {
        System.out.println("B has extended properties from A so A's run will be printed and due to overriding walk of B will be print then B's own method Jog will get printed");
        B obj = new B();
        obj.jog();
        System.out.println("Here we are creating constructor of B so B's walk function will be printed not A");
        A obj2 = new B();
        obj2.walk();
        System.out.println("Its just like normal method calling of Class A");
         A obj3 = new A();
        obj3.walk();
    }
}
