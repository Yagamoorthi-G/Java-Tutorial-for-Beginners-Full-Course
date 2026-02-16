package AbstractKeyword;

/*
 *  ABSTRACT :
 *          abstract class have more than one abstract method
 *          we should declare abstract method in normal class to access the method by using reference objects
 *          we can't create objects for abstract class
 *          abstract class can have both abstract and non-abstract method
 *          we can create reference for abstract method
 *      
 */
abstract class Shape {

    abstract void draw();
    abstract void dis();

    public void display() {
        System.out.println("abstract class display method");
    }

}

class Circle extends Shape {

    void draw() {
        System.out.println("abstract method draw");
    }
    void dis() {
        System.out.println("abstract method dis");
    }

}

class Abstractkeyword {
    public static void main(String[] args) {
        //Circle obj = new Circle();    // we can use this type also
        Shape obj = new Circle();
        obj.display();
        obj.draw();
        obj.dis();
    }
}
