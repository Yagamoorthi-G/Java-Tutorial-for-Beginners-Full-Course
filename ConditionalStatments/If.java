package ConditionalStatments;

/*
 *  DECISION MAKING STATEMENTS : if, if-else, if-else if-else, and nested of all
 *  
 *      if ->   execute the 'if' block if condition is true
 * 
 *           if(condition){
 *                   //statement to be executed 
 *             }
 * 
 * 
 */

class If {

    public static void main(String[] args) {
        int x = 41;

        if (x > 30) { // if the conditon is true it execute the print statement
            System.out.println("if block ");
        }

        if (x > 30) { // first checks this condition if the condition is true
            if (x > 40) { // then it goes down to check if(x>40) and then prints
                System.out.println("nested if block ");
            }
        }

    }
}
