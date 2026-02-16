package StringPrograms;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	  
	    String s = sc.nextLine().toLowerCase();
	    String rev = new StringBuilder(s).reverse().toString();
	    boolean palindrome = s.equals(rev);
	    System.out.println(palindrome);
        sc.close();
	}
}
