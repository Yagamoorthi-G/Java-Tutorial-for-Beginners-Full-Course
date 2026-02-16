package Loops;
/*
 *   WHILE LOOP :
 *         used to iterate a part of the program repeatedly until the specified condition reaches true.
 *         if the Boolean condition becomes false, the loop automatically stops.
 * 
 *          while (condition) {
 *              // code block to be executed
 *              // increment/decrement
 *       }
 * 
 *  NESTED WHILE LOOP :
 *      while loop within another while loop
 *  while (condition) {
 *          // code block to be executed
 *           while (condition) {
 *                  // code block to be executed
 *                  // increment/decrement
 *          }
 *          // increment/decrement
 *  }
 *  
 */
class Whileloop {
    public static void main(String[] args) {
        int i = 1;
       
        System.out.println("WHILE LOOP\n");
        while(i<=5) {
            System.out.println("hi" + i);
            i++;
        }
        


        // nested while loop
        System.out.println("\nNESTED WHILE LOOP\n");
        int k = 1;
        while(k<=3) {
            System.out.println("nested " + k);
            int j = 1;
            while(j<=3) {
              System.out.println("while loop "+ j);
               j++;
            }
            k++;
        }

    }
}

