import java.util.ArrayList;
import java.util.regex.Pattern;

public class Student_Roster {
    private ArrayList<Student> classRosterArrayList = new ArrayList<>();

    public void add(String studentID, String firstName, String lastName, String email, int age, int grade1, int grade2, int grade3) {
        try {
            this.classRosterArrayList.add(new Student(studentID, firstName, lastName, email, age, new int[] {grade1, grade2, grade3}));
        } catch (Exception e) {
            System.out.println("Error adding student: " + studentID + " " + e);
        }
    }

    public void remove(String studentID) {
        try {
            classRosterArrayList.removeIf(student -> student.getStudentID().equals(studentID));
        } catch (Exception e) {
            System.out.println("Student ID does not exist: " + studentID + " " + e);
        }
    }

    // noticed email is not included in req note example and may need updating if intentional
    public void print_all() {
        try {
            for (Student student : classRosterArrayList) {
                student.print();
            }
        } catch (Exception e) {
            System.out.println("Error printing all students: " + e);
        }
    }

    public void print_average_grade(String studentID) {
        try {
            for (Student student : classRosterArrayList) {
                if (student.getStudentID().equals(studentID)) {
                    int[] gradeArray = student.getGrades();
                    double sum = gradeArray[0] + gradeArray[1] + gradeArray[2];
                    double averageGrade = sum / (double) gradeArray.length;
                    System.out.println("Average grade for student ID " + studentID + ": " + averageGrade);
                }
            }
        } catch (Exception e) {
            System.out.println("Error printing average grade for: " + studentID + " " + e);
        }
    }

    // using regex and pattern here for matching
    public void print_invalid_emails() {
        final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        try {
            for (Student student : classRosterArrayList) {
                if (!EMAIL_PATTERN.matcher(student.getEmail()).matches()) {
                    System.out.println("Invalid email: " + student.getEmail());
                }
            }
        } catch (Exception e) {
            System.out.println("Error validating emails: " + e);
        }
    }
}
