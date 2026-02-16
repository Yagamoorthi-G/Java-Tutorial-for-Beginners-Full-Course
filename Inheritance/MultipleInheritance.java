package Inheritance;
/*
 *  MULTIPLE inheritance doesn't support in java
 * 
 *              bcoz to reduce complexity and simplify the language 
 *              it ahve ambigeous exception
 *              there is no scope resolution opertor in java
 *  
 *          We can achieve Multiple inheritance by using "interface"
 * 
 */
class A {
    void show() {
        System.out.println("A class");
    }
}
class B {
    void show1() {
        System.out.println("B class");
    }
}
// class C extends A,B {   // doesn't support like this 

// }
class MultipleInheritance {

    public static void main(String[] args) {
       // System.out.println("Hello World!");
        // C obj = new C();
        // obj.show();
        // obj.show1();        // complie time erroe
    }
}
