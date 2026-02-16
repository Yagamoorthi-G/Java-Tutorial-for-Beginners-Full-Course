package Threads;
/*
 *  Threads :
 *          Thread is very light-weighted process that allows program to operate more efficeinty by running
 *      multi-tasking simultaneously.
 *          Multiple thread are executed parallel at same time is Multi-Threading 
 */
/*
 * to create thread class:
 *          add "extends Thread" to make a class thread
 *          
*/
class A extends Thread{
    void show() {
        for(int i=1; i<=1000; i++) {
            System.out.println("Hi - Class A ");
        }
    }
}
class B extends Thread{
    void show() {
        for(int i=1; i<=1000; i++) {
            System.out.println("Hello - Class B");
        }
    }
}
public class Thread {
   public static void main(String[] args) {
        A obj1 = new A();
        B obj2 = new B();

        obj1.show();
        obj2.show();
   } 
}
