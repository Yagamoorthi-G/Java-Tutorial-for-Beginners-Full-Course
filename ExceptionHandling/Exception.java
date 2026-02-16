package ExceptionHandling;
/*
 *  Types of error :- compile time -> error in code ,run time -> exception ,logical -> human mistake
 *   EXCEPTION -  abnormal condition arise when executing the program
 *  EXCEPTION HANDLING: -> Run-time error
 *         mecahnism to handle run time errors 
 * 
 *          Run-time error types:
 *                    ArthimeticException   - int a = 100/0;
 *                    NullpointerException  - String s = NULL; // eg: sysout(s.length);
 *                    ArrayIndexOutOfBounds - int a[] = new int[5]; // eg: a[6] = 50;
 *                    NumberFormatException - String str = "abc"; // eg: int i = Interger.parseint(str);
 * 
 *  try, catch, throw, finally, throws  
 *             
 * 
 */
public class Exception {
    public Exception(String string) {
    }

    public static void main(String [] args) {
        int i = 3;
        int j = 0;
       // int num[] = new int [4];

        try {
            j = 9 / i;
            // System.out.println(num[8]);
        } 
        catch(ArithmeticException e) {          
            System.out.println("Exception" + e);    
        }
        System.out.println(j);
        System.out.println("end");
        // try {
        //     j = 9 / i;
        //     System.out.println(num[8]);
        // } 
        // catch(ArithmeticException e) {          
        //     System.out.println("Cant divide by zero");    
        // }
        // catch(ArrayIndexOutOfBoundsException e) {           // multiple catch 
        //     System.out.println("Exceed array limit");
        // }
    

        
    }
}
