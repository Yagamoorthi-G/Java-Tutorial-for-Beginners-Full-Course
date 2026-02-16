package Inheritance;
/*
 *      MULTILEVEL :
 *          it is a chain of inheritance
 * 
 *      Base class -> Derived class(Base class1) -> Derived class1
 * 
 *  SYNTAXX :
 *          class A{}
 *          class B extends A{}
 *          class C extends B{}
 *          class main{}
 * 
 */
class Base 
{
    void display() {
        System.out.println("Base Class");
    }

}
class Derived extends Base {    // class Base1

    void display1() {
        System.out.println("Derived class of Base class");
    }

} 
class Derived1 extends Derived {
    
    void display2() {
        System.out.println("Derived1 class of Derivedclass(base)");
    }

}
public class MultilevelInheritance {
    public static void main(String[] args) {
        Derived1 obj = new Derived1();
        obj.display();
        obj.display1();
        obj.display2();    
            
    }
}
