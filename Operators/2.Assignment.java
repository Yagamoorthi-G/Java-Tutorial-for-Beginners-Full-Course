package Operators;
/*
 *  ASSIGNMENT OPERATORS
 *  =,   +=,  -=, *=,  /=,  %=,  &=,  --(pre or post decrement),  ++(pre or post increment)
 */
class Assignment {
    public static void main(String [] args) {
        int num = 9;
        //  By Assignment operators
        num += 10;  // 19
        num -= 5;   // 4 
        num *= 10;  // 90
        num /= 4;   // 2  giver quotient
        num %= 5;   //4 gives remainder
        num--;  // 9    first fetch the value and then decrement
        num++;  // 9    first fetch the value and then increment
        --num;  // 8    first decrement the value and print it
        ++num;  // 10   first increment the value and print it
        System.out.println(num);        
    }   
}
