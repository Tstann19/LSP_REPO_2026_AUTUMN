import java.io.FileWriter;
import java.util.Date;
 
public class CourseRegistration {
 
    public String studentId;
    public String studentName;
    public String email;
    public String courseCode;
    public int creditHours;
 
    public void registerStudent() {
        // calculate tuition
        double tuition = creditHours * 750.0;
 
        // apply discount for heavy course load
        if (creditHours >= 12) {
            tuition = tuition * 0.90;
        }
 
        // print registration confirmation
        System.out.println("Student: " + studentName);
        System.out.println("Course: " + courseCode);
        System.out.println("Tuition: " + tuition);
 
        // save registration to file
        try {
            FileWriter writer = new FileWriter("registrations.txt", true);
            writer.write(studentId + "," + courseCode + "," + tuition + "\n");
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
 
        // send confirmation email
        System.out.println("Sending confirmation email to " + email);
 
        // log registration
        System.out.println("Registration processed at " + new Date());
    }
}

Propose an improved object-oriented design for this system. Use CRC cards to identify major classes, their responsibilities, and their collaborators. You are not required to implement the redesigned classes in Java.
Submit your CRC cards in design.md in org/howard/edu/lsp/midterm/design/doc. Use the following format for each card:

Class: CourseRegistration
Responsibilities: Is responsible by holding multiple courses, the student registering, add/drop classes, total credit hours
and tuition for the course.
Collaborators: Student and Course

Class: Student
Responsibilities: Stores information about a student; id, name, email, validates data about student (checks for same id or proper email).
Collaborators: 

Class: Course
Responsibilities: Holds information about each course; courseCode, name, prereq, credit hours, tuition.
Collaborators: Student