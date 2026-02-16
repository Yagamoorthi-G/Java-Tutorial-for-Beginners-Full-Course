package ConditionalStatments;
/*
 *
 *        if - else ->  execute the 'if' block if condition is true, 
 *                      otherwise execute 'else' block
 * 
 *           if(condition){
 *                  //statement to be executed 
 *           }
 *          else{
 *                  //statement to be executed 
 *          }
 * 
 */

public class IfElse {
    public static void main(String[] args) {
        int x = 40;
        int y = 30;

        if(x > y) {
            System.out.println("if block 'x is greater'");
        }
        else {
            System.out.println("else block!!");
        }

        if( x > 20 && y < 50) {
            System.out.println("Two condition 'if block'");
        }
        else {
            System.out.println("Two condition 'else block'");
        }
    }
}
