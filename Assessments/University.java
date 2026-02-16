package DA;
import java.util.Scanner; 

class Person { 
    String name; 
    int age; 
    Person() { 
        name = "Unknown"; 
        age = 0; 
    } 
    Person(String name, int age) { 
        this.name = name; 
        this.age = age; 
    } 
} 
class Student extends Person { 
    String rollNo; 
    Student() { 
        super();  
        rollNo = "255"; 
    } 
    Student(String name, int age, String rollNo) { 
        super(name, age); 
        this.rollNo = rollNo; 
    } 
    void displayDetails() { 
        System.out.println("Name: " +name); 
        System.out.println("Age: " + age); 
        System.out.println("Roll No: " + rollNo + "\n");  
    } 
} 
public class University { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter number of students: "); 
        int n = sc.nextInt(); 
        sc.nextLine();  
        Student[] students = new Student[n]; 
        for (int i=0; i<n; i++) { 
            System.out.println("\nEnter details for Student " + (i + 1) + ":"); 
            System.out.print("Name: "); 
            String name = sc.nextLine(); 
            System.out.print("Age: "); 
            int age = sc.nextInt(); 
            sc.nextLine(); 
            System.out.print("Roll No: "); 
            String rollNo = sc.nextLine(); 

            students[i] = new Student(name, age, rollNo); 
        } 
        System.out.println("\nStudent Details"); 
        for (Student s : students) { 
            s.displayDetails(); 
        } 
        sc.close();
    } 
} 


