import java.util.Scanner;

public class StudentView {

    Scanner sc = new Scanner(System.in);

    public int menu() {

        System.out.println("\n===== COLLEGE MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("0. Exit");

        System.out.print("Enter Choice: ");
        return sc.nextInt();
    }

    public int getId() {
        System.out.print("Enter Student ID: ");
        return sc.nextInt();
    }

    public String getName() {
        System.out.print("Enter Name: ");
        return sc.next();
    }

    public String getDept() {
        System.out.print("Enter Department: ");
        return sc.next();
    }

    public int getAge() {
        System.out.print("Enter Age: ");
        return sc.nextInt();
    }
}