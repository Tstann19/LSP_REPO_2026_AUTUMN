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

Evaluate the design of the CourseRegistration class. Describe the object-oriented design issues you observe and explain why they may lead to poor structure, maintainability, extensibility, or correctness. You must reference Arthur Riel’s design heuristics discussed in class.

Some issues that I've observed is:
- That this data is not hidden at all and all fields are public, so anyone can change what each variable is set to.
- This code could be called a god class since all the code is in one class, which makes the structure confusing. 
- It's hard-coded to the file, which makes it difficult to test or reuse.
- StudentID, studentName, and email describe what could be another class, which makes the structure more difficult to look through and not organized.
- courseName is defined here but could be put in a class, is not organized nicely.
- This code depends on the interface because of system.out.println, this can't change how confirmations are shown.