package StringPrograms;
import java.util.Scanner;

public class CountVowelsConsonants {
    public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);

	    String s = sc.nextLine().toLowerCase();

	    int vowels = 0, consonants = 0; 
	    for(char c : s.toCharArray()) {
	        if("aeiou".indexOf(c) != -1) {
	            vowels++;
	        }
	        else if(c >= 'a' && c <= 'z'){
	            consonants++;
	        }
	    }
	    System.out.println(vowels + " " + consonants);
        sc.close();
	}
}
