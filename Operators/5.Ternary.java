package Operators;
/*
 * CONDITIONAL OPERATOR(TERNARY OPERATOR) 
 *  ?: -> it return true or false 
 *  if it is true execute the part after questionmark
 *  if it is false execute the part after colon
 */
class Ternary {
    public static void main(String[] args) {
        int n = 5;
        int res = 0;

        res = n % 2 == 0 ? 10 : 20; // if 'n%2==0' is true it return 10 , 
        //                             if 'n%2==0' is false it return 20
        //                             n%2==0 is even condition
        System.out.println(res); //20

    }
   
}
