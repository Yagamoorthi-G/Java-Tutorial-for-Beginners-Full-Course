package Strings;
/*
 * 
 *       string starts with capital letter "String"
 *       String is a non-primitive datatype stores one or more characters 
 *       values stored in heap memory
 *    
 *    some STRING METHODS :
 *       .length();
 *       .charAt(2); or .indexOf('G');
 *       .isEmpty();
 *       .toUpperCase(); .toLowerCase();
 *       .trim();
 *       .replace('old' , 'new');
 *       .equals();    
 *       .equalsIgnoreCase();
 *       .endWith(ga), startsWith(ya);
 *       .compareTo(name1);
 *       .lastIndexOf("a");
 * 
 * 
 */
class Strings {
   public static void main(String [] args) {

      //String name = "Yaga";    // it also works
      String name = new String("Yaga");   // creating String variable/object

      System.out.println(name);
      System.out.println("hi" + name);                // '+' is used to concatenate the two or more  
      System.out.println(name.hashCode());            // to prints hashcode for name "Yaga"
      System.out.println(name.length());              // it prints length of the String
      System.out.println(name.charAt(2));      //  prints the characte at index of 2
      System.out.println(name.concat("moorthi"));       // to concat two Strings



   } 
}
