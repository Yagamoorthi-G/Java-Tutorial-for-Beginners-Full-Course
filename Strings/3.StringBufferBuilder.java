package Strings;
/*
 * 
 *          can't assign StringBuffer variable to String variable
 *            StringBuffer is Thread Safe
 *            String Bulider is not Thread Safe
 * 
 * 
 */
class StringBufferBuilder { 
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Yaga");

        System.out.println(sb.capacity());                  // prints capacity of sb 
        System.out.println(sb.deleteCharAt(1));         // delete the character at the given index position
        System.out.println(sb.append("moorthi"));       // joins two stringbuffer
        System.out.println(sb.insert(6,"Java"));        // index where java starts
        
        System.out.println();   // many more methods are there

    }
}