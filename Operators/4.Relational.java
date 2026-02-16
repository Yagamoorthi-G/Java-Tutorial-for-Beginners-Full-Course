package Operators;
/*  
 *  REALATIONAL OPERATORS : 
 *      Greater than >,  Lesser than <,  
 *      Greater than equal >=, Lesser than equal <=,  
 *      equal to ==,  not equal != 
 */
class Relational {
    public static void main(String[] args) {
        int x = 6;
        int y = 4;

        boolean greater = x > y; // true
        boolean lesser = x < y; // false
        boolean greatequal = x >= y; // true
        boolean lessequal = x <= y; // false
        boolean equality = x == y; // false
        boolean notequal = x != y; // true

        System.out.println(greater);
        System.out.println(lesser);
        System.out.println(greatequal);
        System.out.println(lessequal);
        System.out.println(equality);
        System.out.println(notequal);
    }
}

