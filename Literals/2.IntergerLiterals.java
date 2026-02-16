package Literals;
/*
 *  Integer Literals :
 *      it is a sequence if digits
 *    SYNTAX :
 *      binary = 0bBinaryvalue; // 0b and  '0' and '1'
 * 
 *      hexadeicaml = 0XHexadecimalvalue; //  0x and 1 to 9 and hexa A(10) to F(15)
 * 
 *      octal = 0Octalvalue;
 */
class IntergerLiterals {
    public static void main(String[] args) {

        int num = 0b111; // it coverts binary to decimal
        System.out.println(num);    // 7

        int num1 = 0x2F; // hexadecimal to decimal
        System.out.println(num1);   // 43

        
    }
}
