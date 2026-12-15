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
        String name = sc.nextLine();
        
        System.out.println("enter the usn ");
        String usn = sc.nextLine();
        students.add(new Student(marks,name,usn));



    }
    System.out.println(" stored students == " + students.size() + "  " +  "students ");
    if (!students.isEmpty()) {
    double total = 0;
    double highest = students.get(0).getMarks();
    double lowest = students.get(0).getMarks();
 for ( Student s : students ) {

    double m = s.getMarks();
    if(m > highest){
m = highest ;
    }
    if(m < lowest){

        m = lowest;
    }
    
 }
double  average = total/students.size();
  System.out.println("\nAverage: " + average);
    System.out.println("Highest: " + highest);
    System.out.println("Lowest: " + lowest);


}
else{
    System.out.println(" no students have been entered ");
}

    sc.close();
}