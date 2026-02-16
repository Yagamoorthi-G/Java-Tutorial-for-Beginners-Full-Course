package DA;

import java.util.Scanner;
public class STUDENT {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        if (!input.matches("\\d+")) {
            System.out.println("Enter only integer value");
        } else if (input.length() < 4) {
            System.out.println("Input is less than 4, enter four digit integers");
        } else if (input.length() > 4) {
            System.out.println("Input is more than 4, enter four digit integers");
        } else {
            int[] digits = new int[4];
            for (int i = 0; i < 4; i++) {
                digits[i] = Character.getNumericValue(input.charAt(i));
            }
            for (int i = 0; i < 4; i++) {
                digits[i] = (digits[i] + 5) % 10;
            }
            int temp = digits[0];
            digits[0] = digits[2];
            digits[2] = temp;
            
            temp = digits[1];
            digits[1] = digits[3];
            digits[3] = temp;
            System.out.print("Encrypted integer: ");
            for (int digit : digits) {
                System.out.print(digit);
            }
            System.out.println();
        }
        scanner.close();
    }
}
