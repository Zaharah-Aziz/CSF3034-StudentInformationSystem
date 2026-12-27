package studentinformationsystem;

public class StudentInformationSystem {

    public static void main(String[] args) {

        System.out.println("STUDENT INFORMATION SYSTEM");
        System.out.println("Name: khadijah");
        System.out.println("Student ID: s88880");
        System.out.println("Programme: Bachelor of Computer Science");
        System.out.println("Semester: Semester 1");

        int mark1 = 40;
        int mark2 = 45;
        int total = mark1 + mark2;

        System.out.println("Mark 1: 40 " + mark1);
        System.out.println("Mark 2: 45" + mark2);
        System.out.println("Total Mark: " + total);

        if (total >= 80) {
            System.out.println("Result: Excellent");
        } else if (total >= 50) {
            System.out.println("Result: Good");
        } else {
            System.out.println("Result: Needs Improvement");
        }
    }
}