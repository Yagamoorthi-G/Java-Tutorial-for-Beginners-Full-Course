package MethodOverRiding;
/*
 *      METHOD OVERIDING :
 *          a class must have same method name and parameter 
 *          it is used to achieve run time polymorphism
 *          
 *           
 */
class Calc {

    int add(int n1, int n2) {       // here we are adding n1 and n2
        return n1 + n2;     
    }

}
class AdvCalc extends Calc {

    int add(int n1, int n2) {
        return n1 + n2 + 10;        //here we overriding the method add by 
    }                               //creating the same method and parameter and adding 10 with it

}
 class OverRiding {
    public static void main(String [] args) {

        AdvCalc obj = new AdvCalc();
        int res = obj.add(5,5);
        System.out.println("Overrided and added 10 with" + " : " +  res);
        
    }
}
