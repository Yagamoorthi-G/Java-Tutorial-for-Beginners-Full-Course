package Loops;
/*
 *  FOR LOOP :
 *      for loop is used to iterate a part of the program several times.
 *      looping starts from zero to n or n-1
 * Syntax:
 *          for(initialization; condition; increment/decrement) {    
 *                 //statement or code to be executed    
 *          }  
 * 
 *  NESTED FOR LOOP : used in 2D-arrays, to get row and column values
 * 
 *          for(initialization; condition; increment/decrement) {    
 *                    //statement or code to be executed  
 *                    for(initialization; condition; increment/decrement) {    
 *                            //statement or code to be executed    
 *                    }   
 *           }
 * 

 */
public class Forloop {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            System.out.println("forloop " +i);
        }
        
        //nested for loop

        for(int k = 1; k <= 5; k++){
	        System.out.println("Day "+k);
	        for(int j = 1; j <= 8; j++){
	            System.out.println(" " + (j+3)); // j+3 will concatenate, cannot be added 
	            // we need to give it as (j+3) to add the value with 3
                //                      1 + 3 = 4....
	        }
	    }
        

    }
}

