class A {
    public A(){
        System.out.println("object created");
    }
    public void show() {
        System.out.println("show A");
    }
}
class AnonymousObject {
    public static void main(String [] args) {

        new A().show();    // anonymous object 
                           // can't reuse the same object
    }    
}
