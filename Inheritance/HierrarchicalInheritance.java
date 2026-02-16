package Inheritance;
/*
 *  HEIRRACHICAL INHERITANCE :
 *          two or more base class inherites a single base class
 *                      BaseClass                     
 *                          |
 *           DerivedClass1 <-> DeriveddClass2
 * 
 * SYNTAXX :
 *          class A {}
 *          class B extends A {}
 *          class C extends A {}
 *          class Main{}
 * 
 */
class Base {

    void dis0() {
        System.out.println("Base  class");
    }
}
class Derived1 extends Base {

    void dis1() {
        System.out.println("Derived1 of base");
    }
}
class Derived2 extends Base {

    void dis2() {
        System.out.println("Derived2 of base");
    }
}

public class HierrarchicalInheritance {
    public static void main(String[] args) {

        Derived2 obj = new Derived2();
        obj.dis2();
        obj.dis0();

    //    obj.dis1();   // we cannot call dis1()it by object Derived bcoz it 
                        //is totally a another class it doesn't extendn to derived1 like base extends with derived1
               
    }
}
