package FinalKeyword;
/*
 *  FINAL KEYWORD: 
 *          "final" it can be used with variable, method, class   
 *           if we add final keyword to variable it value became constant 
 *              eg: final pie = 3.14
 *  
 */ 
/*final*/ class Example {           // final class

    final public void show() {          //by adding the final keyword in method 
        System.out.println("Example class");
    }
}
class B extends Example {       // we can't extends the final class

    // public void show() {            // we cannot overridethe show method above
    //     System.out.println("it override the example classs");
    // }
}
class Finalkeyword {
    public static void main(String [] args) {
        Example obj = new Example();
        obj.show();
    }
}
