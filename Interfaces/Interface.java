package Interfaces;
/*
 * INTERFACE :  
 *      "interface" is keyword to create interface
 *       interface method are default "public abstract"
 *       can't create object for interface method, can create reference
 *       only have abstract method, 
 *       interface only have variable like final and static only
 *      
 *      class -> class = extends
 *      class -> interface = implements
 *      interface -> interface = extends
 */
interface Animal {
    void name();
    void sound();
}
interface Bird {
    void bname(); 
    void bsound();
}                               
class Dog implements Animal,Bird { 
    // we can implement multiple interface by using this method 
    // class + interface = implements
    // should declare interface method in class it must be in "public" interface method
    public void name() {
        System.out.println("Dog");
    }
    public void sound() {
        System.out.println("Bark");
    }
    public void bname() {
        System.out.println("Crow");
    }
    public void bsound() {
        System.out.println("kaka");
    }
}
class Interface {
    public static void main(String[] args) {
        Dog obj = new Dog();
        obj.name();
        obj.sound();   
        obj.bname();
        obj.bsound();
    }    
}
