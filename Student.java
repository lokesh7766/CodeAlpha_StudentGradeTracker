Public class Student{
 private int marks;
 private String name;
 private String usn ;

Student(int marks, String name, String usn ){

    this.marks = marks ;
    this.name = name ;
    this.usn = usn;

}
public String getName(){
    return name;
}
public  String getUsn(){
    return usn ;

}
public int getMarks(){

    return marks;
    
}

}
