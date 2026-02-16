package Operators;
/*
 *  used to perform athimetic operations
 *      Adddition + , Substraction - , Multiplication * , Division / , Modulus % 
 */
class Arithmetic {
    public static void main(String[] args) {
        int a = 9;
        int b = 3;
        int add = a + b;    // 12
        int sub = a - b;    // 6
        int mul = a * b;    // 27
        int div = a / b;    // 3 it gives quotient values
        int mod = a % b;    // 0 it gives remainder value
        
        System.out.println(add);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
        System.out.println(mod);
    }
}
