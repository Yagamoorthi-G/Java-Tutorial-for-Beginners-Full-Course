package ConditionalStatments;

/*
 *   SWITCH STATEMENTS :
 *      executes one statement from multiple conditions
 * 
 *      switch(expression){
 *       case value1:
 *       //statement to be executed
 *       break;     // to terminated case 1 and go to check case 2 
 *       case value2:
 *       //statement to be executed
 *       break;
 *       default:
 *       //statement to be executed   
 *       }
 * 
 */

public class Switch {
    public static void main(String[] args) {
        int n = 5;
        switch (n) {
            case 1:
                System.out.println("Sunday"); // if n = 1 it prints sunday
                break;
            case 2:
                System.out.println("Monday"); // if n = 2 it prints sunday
                break;
            case 3:
                System.out.println("Tuesday"); // if n = 3 it prints tuesday
                break;
            case 4:
                System.out.println("Wednesday"); // if n = 4 it prints wednesday
                break;
            case 5:
                System.out.println("Thursday"); // if n = 5 it prints thursday
                break;
            case 6:
                System.out.println("Friday"); // if n = 6 it prints friday
                break;
            case 7:
                System.out.println("Saturday"); // if n = 7 it prints saturday
                break;
            default:
                System.out.println("Enter the valid number"); // if n is greater than 7 or less than 1
        }
    }
}
