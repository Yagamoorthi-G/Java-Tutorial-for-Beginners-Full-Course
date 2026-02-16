package Arrays;

/*
 *      ARRAY OF OBJECTS :
 *             allows to store primitive datatypes in array
 *             we can store multiple objects in array
 *             it only store reference of the object not the object itself
 * 
 *         SYNTAX :
 *              Classname [] Objectname;
 *              Classname objectname = new Classname[size];                
 *                  
 *           Types:                    
 *                 by separate method    
 *                 by constructor
 * 
 */
class Student {
    // BY CONSTRUCTOR
    // int id;
    // String sub;
    // Student(int id, String sub) {
    //     this.id = id;
    //     this.sub = sub;
    // }
    // public void display(){
    //     System.out.println(id + ":" + sub);
    // }

    // BY SEPARATE METHOD
    int rollno; // all are instance variable, becoz they belong to a class not the method
    String name;
    int marks;
}

class ArrayOfObject {
    public static void main(String[] args) {
        // BY CONSTRUCTOR
        // Student[] arr;
        // arr = new Student[2];
        // arr[0] = new Student(17,"JAVA");
        // arr[1] = new Student(27,"HTML"); 
        // arr[0].display();
        // arr[1].display();  


        // BELOW IS SEPARATE METHOD
        Student s1 = new Student(); 
        s1.rollno = 07;
        s1.name = "Yaga";
        s1.marks = 82;
        Student s2 = new Student();
        s2.rollno = 11;
        s2.name = "Joker";
        s2.marks = 62;

        // creating ARRAY OF STUDENTS(array of objects)
        Student students[] = new Student[2];
        students[0] = s1; // assigning values the array
        students[1] = s2;

        for (int i = 0; i < students.length; i++) {     // printing the array of students object
            System.out.println(students[i].rollno + " : " + students[i].name + " : " + students[i].marks);
        }
    }
}
