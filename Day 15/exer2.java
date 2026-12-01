import java.util.Scanner;
    class Student
{
    int studentId;
    String studentName;
    String course;
    double fees;

    Student(int studentId, String studentName,
            String course, double fees)
    {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.fees = fees;
    }

    @Override
    public String toString()
    {
        return studentId + " " + studentName
               + " " + course + " " + fees;
    }
}

public class exer2
{
    public static void main(String[] args)
    {
        Student s1 = new Student(101, "Mohanapriya",
                                 "Java", 25000);
        Student s2 = new Student(102, "Abi", "Python",
                                 20000);
        System.out.println(s1);
        System.out.println(s2);
    }
}
    

