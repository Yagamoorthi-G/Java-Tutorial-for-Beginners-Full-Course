package ClassObject;
/*
 *      OBJECT : 
 *          everything is an OBJECT
 *          every OBJECT has PROPERTIES and BEHAVIOUR
 *          OBJECT is instance of the class
 * 
 *      CLASS :
 *          group of objects have common properties
 *          class contain : constructor, method(),....
 * 
 *          SYNTAX :
 *                  class Classname {
 *                      //
 *                      method(); // visibilitymode returntype methodname();
 *                  }
 * 
 */
class Demo {
// public variable can be accessed anywhere of the program

// vibisilitymode returntype methodname(){ }
    public int add(int num1, int num2) 
    {
        System.out.println("Add Method \n");
        int r = num1 + num2;
        return r;
    }
}

class ClassandObjects {
    public static void main(String[] args) {
        int n1 = 6,  n2 = 4;            
        // to create object for class
        // classname objectname = new classname(); 
        // new is Space Consumption 
        Demo obj = new Demo(); 
        int res = obj.add(n1, n2); // or int res = obj.add(10, 10); both works
        
        
        System.out.println(res);

    }
}