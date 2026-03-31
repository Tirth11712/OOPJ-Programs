import java.util.*;
class College {
    String collegeName;
    College(String collegeName) {
        this.collegeName = collegeName;
    }
    class Admission {
        String studentName;
        String course;
        void accept() {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter student name: ");
            studentName = sc.nextLine();
            System.out.print("Enter course: ");
            course = sc.nextLine();
        }
        void display() {
            System.out.println("College Name: " + collegeName);
            System.out.println("Student Name: " + studentName);
            System.out.println("Course: " + course);
        }
    }
}
class P3_2 {
    public static void main(String[] args) {
        College c = new College("ABC College");
        College.Admission a = c.new Admission();
        a.accept();
        a.display();
    }
}

