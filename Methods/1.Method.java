package Methods;
/*
 *      METHOD:
 *          method has its own behaviour
 *          method runs only if we call or invoke it
 *          method name + parameter = method Signature
 * 
 *      SYNTAX :
 * 
 *          accessspecifier returntype methodName() {
 *              //body of the method
 *          }
 * 
 */

class Laptop {
    public void watchMovie() {
        System.out.println("Watching Movie");
    }

    public String getPen(int cost) {
        if( cost >= 10)
            return "Here is your pen";
        //else
         return "Not enough give more";    
    }
}

class Method {
    public static void main(String[] args) {

        Laptop obj = new Laptop(); // obj is reference variable
        obj.watchMovie();


        String s = obj.getPen(20);
        System.out.println(s);

    }
}
