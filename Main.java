import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Student> students = new ArrayList<>();
    System.out.println("enter the number of students");
    int count = sc.nextInt();
    sc.nextLine();
    for (int i = 0; i < count; i++) {
      
        System.out.println("enter the name \n");
        String name = sc.next();

        System.out.println("enter the usn ");
        String usn = sc.next();
          
        int marks; 
        while(true){
try{
    System.out.println("enter the marks 0 to 100");
    marks = sc.nextInt();
       sc.nextLine();
                    if (marks >= 0 && marks <= 100) {
                        break;
                    }
                    System.out.println("Marks must be between 0 and 100.");
}
catch( InputMismatchException e){
    System.out.println("error " + e.getMessage());
    System.out.println("enter correct number");
}
    
        }
        students.add(new Student(marks, name, usn));

    }
    System.out.println(" stored students == " + students.size() + "  " + "students ");
    if (!students.isEmpty()) {
        double total = 0;
        double highest = students.get(0).getMarks();
        double lowest = students.get(0).getMarks();
        for (Student s : students) {

            double m = s.getMarks();
            if (m > highest) {
                m = highest;
            }
            if (m < lowest) {

                m = lowest;
            }

        }
        double average = total / students.size();
        System.out.println("\nAverage: " + average);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);

    } else {
        System.out.println(" no students have been entered ");
    }

System.out.printf("%-15s%-12s%6s%n", "Name", "USN", "Marks");
System.out.println("-".repeat(20));
    for (Student s : students) {
        System.out.printf("%-15s %-12s %6.2f%n",
                s.getName(), s.getUsn(), s.getMarks());
    }
    System.out.println();
        while (running) {
        System.out.println("\n===== Student Grade Tracker =====");
        System.out.println("1. Add student");
        System.out.println("2. View report");
        System.out.println("3. Search by USN");
        System.out.println("4. Exit");
        System.out.print("Choose: ");
    int choice;
try {
    choice = nextInt();
sc.nextLine();
    
} catch (Exception e) {
System.out.print(e)
    // TODO: handle exception
}  switch (choice) {
            case 1:
                addStudent(sc, students);
                break;
            case 2:
                showReport(students);
                break;
            case 3:
                searchByUsn(sc, students);
                break;
            case 4:
                running = false;
                System.out.println("Goodbye!");
                break;
            default:
                System.out.println("Invalid choice. Pick 1 to 4.");
        }
    }    
    
    
    sc.close();
}