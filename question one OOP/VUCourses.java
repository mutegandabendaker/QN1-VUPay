
package vupay.vucourses;


import java.util.Scanner;

public class VUCourses {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String moduleCode = "";
        String courseName = "";
        int tuition = 0;
        boolean validCode = false; // flag to check if user entered correct code

        // Step 1: Show available courses in a neat table
        System.out.println("Welcome to Victoria University Kampala - VUPay");
        System.out.println("Here are the available courses and their Module Codes:");
        System.out.println("-----------------------------------------------------------");
        System.out.println("Module Code\tCourse Name\t\t\t\tTuition (UGX)");
        System.out.println("-----------------------------------------------------------");
        System.out.println("BSF\t\tBSc. Software Engineering\t\t900000");
        System.out.println("BIT\t\tBSc. Information Technology\t\t750000");
        System.out.println("BCS\t\tBSc. Computer Science\t\t\t800000");
        System.out.println("BCE\t\tBSc. Computer Engineering\t\t950000");
        System.out.println("-----------------------------------------------------------");

        // Step 2: Keep asking until a valid Module Code is entered
        while (!validCode) {
            System.out.print("Enter Module Code: ");
            moduleCode = input.nextLine().toUpperCase(); // convert input to uppercase

            // Step 3: Check module code
            if (moduleCode.equals("BSF")) {
                courseName = "BSc. Software Engineering";
                tuition = 900000;
                validCode = true;
            } else if (moduleCode.equals("BIT")) {
                courseName = "BSc. Information Technology";
                tuition = 750000;
                validCode = true;
            } else if (moduleCode.equals("BCS")) {
                courseName = "BSc. Computer Science";
                tuition = 800000;
                validCode = true;
            } else if (moduleCode.equals("BCE")) {
                courseName = "BSc. Computer Engineering";
                tuition = 950000;
                validCode = true;
            } else {
                // Step 4: Wrong code entered
                System.out.println("Wrong Module Code details. Please try again!");
            }
        }

        // Step 5: Print the course details neatly
        System.out.println("\nYou have selected:");
        System.out.println("Course Name:\t" + courseName);
        System.out.println("Module Code:\t" + moduleCode);
        System.out.println("Tuition:\tUGX " + tuition);
    }
}


