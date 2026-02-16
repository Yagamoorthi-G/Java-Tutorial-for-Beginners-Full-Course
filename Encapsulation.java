/*
 *      ENCAPSULATION :
 *              a process of wrapping code and data together into single unit
 *              simply hiding the sensitive details from others
 *                  
 *                  To create make this      
 *                      we should declare class variable/attributes as private,
 *                      we can get that data using set and get data method
 *          
 *      Syntax :
 *          class Classname {
 *            //  accessspecifier datatype variablename;
 *          }
 * 
 *we can use any name instead of "getAge()" or "getCode" 
 *                            like abc() or xyz() and we need to change everywhere where we used this name
 * 
 */
class Human {
    private int age;
    private String code;

    public int abc() {       // getting the private attribute value
        return age;
    }
    public void setAge(int num) {      // setting the values to private attributes
        age = num;
    }

    public String getCode() {   //getting the private attribute value
        return code;
    }
    public void setCode(String str) {     // setting the values to private attributes
        code = str;
    }

}
class Encapsulation {
    public static void main(String[] args) {
        Human obj = new Human();
        
        obj.setAge(17);             // assing values with help of method
        obj.setCode("X!@%Y");       // and accessing the values with help of method

        System.out.println(obj.abc() + " : " + obj.getCode());  
        
        // using object and "get" method name to access private attributes
    }    
}

//  we can make use of vs code IDE to create get and set 
//            rightclick -> sourceaction -> generate getter and setters -> select variable -> ok