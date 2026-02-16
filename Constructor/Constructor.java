package Constructor;
/*
 *  CONSTRUCTOR :
 *      constructor name and classname should be same 
 *      there is no return type
 *      starts with capital letter() 
 *      it is a special method , it has same name as classname
 *      
 * 
 * 
 * 
 */
class Human {
    private int age;
    private String code;

    public Human() {
        System.out.println("In Constructor");
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {       
        this.age = age;                 
    }                                   
    public String getCode() {           
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }

    

}
class Constructor {
    public static void main(String[] args) {
        Human obj = new Human();
     //   Human obj1 = new Human();   //evreytime we create a object it call the constructor automatically

        System.out.println(obj.getAge() + " : " + obj.getCode());

        
        // obj.setAge(20);
        // obj.setCode("X!@%Y");

       // System.out.println(obj.getAge() + " : " + obj.getCode());
    }
}
