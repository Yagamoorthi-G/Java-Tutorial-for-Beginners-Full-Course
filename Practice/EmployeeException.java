package Practice;


class Employee {
    int id, age, exp;
    String name;

    // void getData() {
    //     Scanner get = new Scanner(System.in);
    //     id = get.nextInt();
    //     name = get.nextLine();
    //     age = get.nextInt();
    //     exp = get.nextInt();
    // }

    void display() {
        System.out.println(id + "" +name + "" + age + "" + exp );
    }
}

class User extends Exception {
    public User (String name) {
        super(name);
    }
}

public class EmployeeException {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.age = 20;
        e.display();
        int age = 20, exp = 20;

        try {
            if(age > 18 && age < 58) {
                if(exp > 18 ){
                    throw new SecurityException();
                } 
            }
        }   catch(SecurityException s) {
            System.out.println("Age is greater than 18 and less than 58");
            System.out.println("Expereince is more than 18");
        } 


    }
}
