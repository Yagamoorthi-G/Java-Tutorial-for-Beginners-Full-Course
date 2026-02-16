package Inheritance;
/*
 *  INHERITANCE :
 *    is - a
 *    ability to a inherit the property and behaviour of one class(base,parent,super) to another class(child,derived,sub) 
 *      simply one class acquires all the properites oand behaviour of parent class 
 *          
 * Syntax :
 * 
 *   class SubClass 'extends' SuperClass {
 *          // methods
 *   }
 *          "extends" is the keyword that is used to inherit all the porperties and behaviour of another class
 * 
 * Pros: Code Reusability
 *      
*/
class Calc {

    public int add(int n1 ,int n2) {
        return n1 + n2;
    }
    public int sub(int n1 ,int n2) {
        return n1 - n2;
    }
}
class AdvCalc extends Calc{

    public int div(int n1 ,int n2) {
        return n1 / n2;
    }
    public int multi(int n1 ,int n2) {
        return n1 * n2;
    }
}
class Inheritance {
    public static void main(String[] args) {
        AdvCalc obj = new AdvCalc();
        int a = obj.add(2,8);
        int s = obj.sub(12,2);
        int m = obj.multi(2,8);
        int d = obj.div(8,4);

        System.out.println(a + " " + s + " " + m + " " + d );

    }
}
