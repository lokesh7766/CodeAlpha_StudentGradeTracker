import java.util.Scanner;
import java.util.ArrayList;

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Student> students = new ArrayList<>();
    System.out.println("enter the number of students");
    int count = sc.nextInt();
    sc.nextLine();
    for (int i = 0; i < count; i++) {
        System.out.println("enter the marks");
        int marks = sc.nextInt();
        System.out.println("enter the name");
        String name = sc.next();
        System.out.println("enter the usn ");
        String usn = sc.next();
        students.add(new Student(marks,name,usn));



    }
    System.out.println(" stored students == " + students.size() + "students ");

    sc.close();
}