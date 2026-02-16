package Loops;
/*
 *  DO WHILE LOOP :
 *      Always runs the loop atleast one time even the contion is false
 *      do-while loop is called an exit control loop
 *      becoz the code block is executed before the condition is checked.
 * 
 *          do{    
 *                  //code to be executed / loop body  
 *                  //update statement   
 *              }while (condition);  
 * 
 */
public class DowhileLoop {
    public static void main (String [] args) {
        
        int i = 1;

        do{
            System.out.println("hi " + i);
            i++;
        }while(i<=3) ;
    }
}

