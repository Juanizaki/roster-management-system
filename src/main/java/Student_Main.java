public class Student_Main {
    public static String[] students = {
            "1,John,Smith,John1989@gmail.com,20,88,79,59",
            "2,Suzan,Erickson,Erickson_1990@gmailcom,19,91,72,85",
            "3,Jack,Napoli,The_lawyer99yahoo.com,19,85,84,87",
            "4,Erin,Black,Erin.black@comcast.net,22,91,98,82",
            "5,Juan,Ramos,jram878@wgu.edu,31,83,90,89",
    };

    public static void main(String[] args) {
        Student_Roster roster = new Student_Roster();

        for (String student : students) {
            String[] parts = student.split(",");
            roster.add(
                parts[0],                       // studentID
                parts[1],                       // firstName
                parts[2],                       // lastName
                parts[3],                       // email
                Integer.parseInt(parts[4]),     // age
                Integer.parseInt(parts[5]),     // grade1
                Integer.parseInt(parts[6]),     // grade2
                Integer.parseInt(parts[7])      // grade3
            );
        }

        roster.print_all();
        roster.print_invalid_emails();

        for (String student : students) {
            String studentID = student.split(",")[0];
            roster.print_average_grade(studentID);
        }

        roster.remove("3");
        roster.remove("3");
    }
}
