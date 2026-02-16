package SuperKeyword;
/*
 * 
 * 
 *      every constructor first statement is super()
 *      super() calls the constructor of the super class
 *      every class in java extends the object class , object is class in java 
 * 
*/

class A { // superclass

    public A() {
        super();
        System.out.println("A");
    }

    public A(int n) {
        super();
        System.out.println("in int A");
    }
}

class B extends A { // subclass

    public B() {
        // super();
        System.out.println("B");
    }

    public B(int n) {
        super(5);
        System.out.println("in int B");
    }
}

class SuperKeyword {
    public static void main(String[] args) {
        // B obj = new B(); // calls the default constructor
        B obj1 = new B(3); // calls the parameterized constrcutor- why it is calling default A and paramter B
        
        
        obj1.notify();      // dont care
    }
}
