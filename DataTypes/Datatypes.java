package DataTypes;

/*
 *  DATATYPES :
 *   Primitive data types : 
 *          Datatype -> Keyword -> Bits -> Bytes -> Range
 *         integer  | int     | 32        | 4    |
 *         float    | float   | 32        | 4    |
 *         double   | double  | 64        | 8    |
 *         long     | long    | 64        | 8    |
 *         boolean  | boolean | -         | -    |
 *         short    | short   | 16        | 2    |
 *         character| char    | 16        | 2    |
 *         byte     | byte    | 8         | 1    |
 *        
 *  
 */
public class Datatypes {

    public static void main(String[] args) {
        // int num = 99_99_99_999;
        // integer datatype holding the max value and underscore doesn't affect the
        // value or while printing the value

        int i = 23;
        // stores whole numbers without decimals 123 to -123
        double d = 5.123456789;
        // double stores fractional numbers and upto 15 decimal points
        float f = 6.1234567f;
        // float stores fractional numbers and upto 7 decimal points
        char c = 'a';
        // char stores single character and ASCII(American Standard Code for Information
        // Interchange) values
        boolean b = true;
        // boolean stores value of true or false || 0 or 1
        byte by = 127;

        long l = 999999999l;

        short s = 10;

        System.out.println(i);
        System.out.println(d);
        System.out.println(f);
        System.out.println(c);
        System.out.println(b);
        System.out.println(by);
        System.out.println(s);
        System.out.println(l);

    }
}
/*
 * PRIMITIVE DATA TYPES :
 * Integral -> integer -> int(4 bytes),long(8 bytes),short(2 bytes),byte(1 byte)
 * Floating point -> double(8 bytes),float(4 bytes)
 * Character -> char(2 bytes)
 * Boolean -> boolean('T' & 'F') or('0' & '1')
 * `~`
 * NON PRIMITIVE DATA TYPES :
 * String
 * Array
 * Class
 */
// class Datatypes 
// {
//     public static void main(String[] args) 
//     {
//         int i = 11;
//         long l = 56782l;
//         short s = 1234;
//         byte by = 9;

//         double d = 5.21345670;
//         float f = 3.1245f;

//         char c = 'P'; // single quote only

//         boolean b = false;

//         System.out.println(i);
//         System.out.println(l);
//         System.out.println(s);
//         System.out.println(by);
//         System.out.println(d);
//         System.out.println(f);
//         System.out.println(c);
//         System.out.println(b);

//     }
// }
