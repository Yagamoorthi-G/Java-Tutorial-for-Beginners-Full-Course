package TypeCasting;

/*
 *  TYPE CASTING
 *      Implicit/Automatic: 
 *              Both type should be compactable
 *              Datatype should be wider than the source type
 * 
 *            SYNTAX:
 *                  datatype variable = value;
 *                  datatype2 (variable2) = variable;
 *      
 *      Explicit/Manual:
 *              Done manually by plcaing the type in paranthesis ifront of the value
 * 
 *            SYNTAX:
 *                  datatype variable = value;
 *                  datatype2 varaiable2 = (datatype2) variable;
 */
class Typecasting {
    public static void main(String[] args) {

        // example for Implcit
        int num = 22; // 22
        double num2 = num; // 22.0
        System.out.println(num2);

        // example for Explicit
        double d = 9.0; // 9.0
        int n = (int) d; // 9
        System.out.println(n);
    }
}
