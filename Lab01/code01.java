import java.util.*;

class Student {
    String usn, name;

    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter USN: ");
        usn = sc.next();
        System.out.print("Enter Name: ");
        name = sc.next();
    }

    void display() {
        System.out.println(usn + "  " + name);
    }
}

public class code01 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.accept();
        s2.accept();

        System.out.println("\nStudent Details:");
        s1.display();
        s2.display();
    }
}
