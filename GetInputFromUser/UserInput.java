package GetInputFromUser;
/*
 *  Getting input from user    
 *      first we have to import Scanner class using        
 * Syntax:
 *      import java.util.Scanner;
 *      
 *      //in Main function declare
 *      Scanner objectName = new Scanner(System.in);
 * 
 *      Then we get user input by using objectName .
 *          
 */

import java.util.Scanner;
class UserInput {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your Name: ");
        String name = scanner.nextLine();
        System.out.println(name);

    }
}
