package Methods;

/* 
 *  METHOD OVERLOADING :
 *         Many methods have same name with different parameter
 *         class can have multiple methods having same name but different in parameters
 *         java doesn't allow methodsto have same name and same parameter more than once
 *    
 *    Two ways:     * By changing number of arguments
 *                  * By changing the data type
 * 
 * 
*/

class Overloading {
    public int add(int a,int b) {
        return a + b;
    }
    public int add(int a,int b,int c) {             // changing the number of arguments
        return a + b + c;
    }
    public double add(double a,double b,double c) {     // changing the data type
        return a + b + c;   
    }
}
class MethodOverloading {
   public static void main(String [] args) {
    
    Overloading obj = new Overloading();
 
    int res = obj.add(7,3);
    System.out.println(res);
 
    int var3 = obj.add(7,3,5);
    System.out.println(var3);
 
    double doub3 = obj.add(2.5,2.5,5.0);
    System.out.println(doub3);

   } 
}
