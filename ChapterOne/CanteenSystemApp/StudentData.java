package ChapterOne.CanteenSystemApp;
/***
 * This class will be used to store and manage student data for the Canteen System App.
 * Includes login credentials and registration information using Arrays.
 * At a later stage we will deploy this application to a database, but for now we will use Arrays to store the data.
*/
public class StudentData extends App {
    // Arrays to store student data
    private String[] studentNames = new String[100]; // Array to store student names
    private String[] studentIDs = new String[100]; // Array to store student IDs
    private String[] studentPasswords = new String[100]; // Array to store student passwords
    //Dummy data for testing purposes
    public StudentData() {
        studentNames[0] = "Riyaan";
        studentIDs[0] = "S001";
        studentPasswords[0] = "password123";
        studentNames[1] = "Farhaan";
        studentIDs[1] = "S002";
        studentPasswords[1] = "password456";
    }

    // Method to register a new student
    public void registerStudent(String name, String id, String password) {
        for (int i = 0; i < studentNames.length; i++) {
            if (studentNames[i] == null) { // Find the first empty slot in the array
                studentNames[i] = name;
                studentIDs[i] = id;
                studentPasswords[i] = password;
                System.out.println("Student registered successfully!");
                return;
            }
        }
        System.out.println("Registration failed. Maximum number of students reached.");
    }

    // Method to login a student
    public String loginStudent(String id, String password) {
        for (int i = 0; i < studentIDs.length; i++) {
            if (studentIDs[i] != null && studentIDs[i].equals(id) && studentPasswords[i].equals(password)) {
                System.out.println("Login successful! Welcome " + studentNames[i]);
                return studentNames[i];
            }
        }
        System.out.println("Login failed. Invalid ID or password.");
        return null;
    }
    
}
