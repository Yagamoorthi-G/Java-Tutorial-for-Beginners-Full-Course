package ExceptionHandling;
/*
 * try execute only if tere is no exception else catch will execute
 * 
 */
class MultiCatch {
    public static void main(String[] args) {
        int i = 0;
        int j = 0;
       int num[] = new int [4];

        
        try {
            j = 9 / i;
            System.out.println(num[8]);
        } 
        catch(ArithmeticException e) {          
            System.out.println("Cant divide by zero");    
        }
        catch(ArrayIndexOutOfBoundsException e) {           // multiple catch 
            System.out.println("Exceed array limit");
        }
        // catch(Exception a) {     // we don't use this on the after the try, bcoz it handles all the exception
        //    System.out.println("Exception occured");
        // }

        System.out.println(j);
        System.out.println("end");
    }    
}
