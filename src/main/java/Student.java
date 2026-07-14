public class Student {
    private String studentID;
    private String firstName;
    private String lastName;
    private String email;
    private int age;
    private int[] grades;

    public Student() {
        this.studentID = "";
        this.firstName = "";
        this.lastName = "";
        this.email = "";
        this.age = 0;
        this.grades = new int[3];
    }

    public Student(String studentID, String firstName, String lastName, String email, int age, int[] grades) {
        this.studentID = studentID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.grades = grades;
    }

    public String getStudentID() {
        return studentID;
    }
    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int[] getGrades() {
        return grades;
    }
    public void setGrades(int[] grades) {
        this.grades = grades;
    }

    // format may need tweaking but will rock this for now
    public void print() {
        System.out.println(getStudentID() + "\t" + "First Name: " + getFirstName() + "\t" + "Last Name: " + getLastName() + "\t" + "Email: " + getEmail() + "\t" + "Age: " + getAge() + "\t" + "Grades: {" + getGrades()[0] + ", " + getGrades()[1] + ", " + getGrades()[2] + "}");
    }
}
