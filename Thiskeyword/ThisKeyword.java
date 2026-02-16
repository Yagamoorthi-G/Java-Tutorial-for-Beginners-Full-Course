package Thiskeyword;
/*
 *      this Keyword
 *                  reference variable refers current object
 *                  it is used to refer the current class instance variable
 *                  it is also used to invoke the constructor implicitly
 *                  it will execute the constructor the same class, it calls superclass
 *                                     
 *           
 */
class Human {
    private int age;
    private String code;

    public int getAge() {
        return age;
    }
    public void setAge(int age) {       // age = -> is local variable
        this.age = age;                 // we need to change the local variable to instance by using "this" keyword 
    }                                   //this is represent current object,
    public String getCode() {           //       means object calling method getAge called
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }

    

}
class ThisKeyword {
    public static void main(String[] args) {
        Human obj = new Human();

        obj.setAge(20);
        obj.setCode("X!@%Y");

        System.out.println(obj.getAge() + " : " + obj.getCode());
    }
}
