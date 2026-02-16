package Operators;
/*
 * LOGICAL OPERATORS :
 *  Ampersand       Pipe            Exclamatory
 *  AND (&&),       OR (||),        NOT (!)
 *  T T -> T        T T -> T        T -> F
 *  T F -> F        T F -> T        F -> T
 *  F T -> F        F T -> T
 *  F F -> F        F F -> F
 *  
 */
class Logical {
    public static void main(String [] args) {
        int a = 10;
        int b = 5;
        int x = 5;
        int y = 10;
        
        boolean and = a > b && x > y;  // false. both condition need to be satsified
        boolean or = a > b || x > y;   // true.  either one condtion to satsified
        boolean not = b!=x;            // false. it gives opposite, if statement is true it gives false, 
        //                                                            if statement is false it gives true .
        boolean big = a > b || x > y || a < 10; // true - first condition satsified


        System.out.println(and);
        System.out.println(or);
        System.out.println(not);
        System.out.println(big);
    }
}
