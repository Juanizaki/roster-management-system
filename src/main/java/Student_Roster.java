import java.util.ArrayList;
import java.util.regex.Pattern;

public class Student_Roster {
    private final ArrayList<Student> classRosterArrayList = new ArrayList<>();

    public void add(String studentID, String firstName, String lastName, String email, int age, int grade1, int grade2, int grade3) {
        Student student = new Student();
        student.setStudentID(studentID);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setAge(age);
        student.setGrades(new int[] {grade1, grade2, grade3});
        this.classRosterArrayList.add(student);
    }

    public void remove(String studentID) {
        boolean removed = classRosterArrayList.removeIf(student -> student.getStudentID().equals(studentID));
        if (!removed) {
            System.out.println("Student with the following ID was not found: " + studentID);
        } else {
            System.out.println("Student with the following ID was removed: " + studentID);
        }
    }

    // noticed email is not included in req note example and may need updating if intentional
    public void print_all() {
        for (Student student : classRosterArrayList) {
            student.print();
        }
    }

    public void print_average_grade(String studentID) {
        for (Student student : classRosterArrayList) {
            if (student.getStudentID().equals(studentID)) {
                int[] gradeArray = student.getGrades();
                int sum = gradeArray[0] + gradeArray[1] + gradeArray[2];
                int averageGrade = sum / gradeArray.length;
                System.out.println("Average grade for student ID " + studentID + ": " + averageGrade);
            }
        }
    }

    // using regex and pattern here for matching
    public void print_invalid_emails() {
        final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        for (Student student : classRosterArrayList) {
            if (!EMAIL_PATTERN.matcher(student.getEmail()).matches()) {
                System.out.println("Invalid email: " + student.getEmail());
            }
        }
    }
}
