package ConditionalStatments;
/*
 * 
 *       if - else if - else ->  executes one condition from multiple statements 
 * 
 *            if(condition){
 *                  //statement to be executed 
 *              }
 *              else if(condition){
 *                  //statement to be executed 
 *              }
 *              else{
 *                  //statement to be executed 
 *              }
 * 
 */

public class IfElseifElse {
    public static void main(String[] args) {
        int x = 10;
        int y = 40;
        int z = 30;

        if (x > y && x > z) {
            System.out.println("if block 'x is great'");
        } 
        else if (y > x && y > z) {
            System.out.println("else if block 'y is great'");   // we can add multiple 'else if' condition. 
        } 
        else {
            System.out.println("else block 'z is great'");

        }

    }
}
