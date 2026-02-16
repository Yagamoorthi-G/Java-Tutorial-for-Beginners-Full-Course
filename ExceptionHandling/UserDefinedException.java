package ExceptionHandling;
/*
 *  USER DEFINED EXCEPTION :
 *      need to create class for exception
 *      create constructor for exception
 *      we need to get all from parents
 *      use "extends Exception" in parent class
 * 
 */
class YagaException extends Exception {  //getting all the features of exception by "extends Exception" 
    public YagaException(String str) {
        super(str);
    }
}
public class UserDefinedException {
    public static void main(String[] args) {
        // int i = 20;
        // int j = 0;

        // try {
        //     j = 18 / i;
        //     if (j == 0) 
        //     // need to create object for exception
        //     throw new YagaException("Yaga exception");
        // }                                                   // #same code working in other compilers
        //                                                     // #problem with vs code
        // catch(YagaException e) {
        //     j = 18 /1;
        //     System.out.println("default output" + e);
        // }
        System.out.println("Bye");
    }
}
