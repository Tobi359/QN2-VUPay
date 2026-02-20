package IsraelTshimanga.VUPay;

import java.util.Scanner;

public class VUCourses {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("     WELCOME TO VUPAY    ");
        System.out.println("================================");
        System.out.println("Enter Module Code (e.g., BSF, BIT, BCS, BCE): ");

        String moduleCode = input.nextLine().trim().toUpperCase();

        String moduleName = "";
        double tuition = 0.0;
        boolean found = false;

        
        if (moduleCode.equals("BSF")) {
            moduleName = "BSc. Software Engineering";
            tuition = 900000;
            found = true;
        } else if (moduleCode.equals("BIT")) {
            moduleName = "BSc. Information Technology";
            tuition = 750000;
            found = true;
        } else if (moduleCode.equals("BCS")) {
            moduleName = "BSc. Computer Science";
            tuition = 800000;
            found = true;
        } else if (moduleCode.equals("BCE")) {
            moduleName = "BSc. Computer Engineering";
            tuition = 950000;
            found = true;
        }

        
        if (found) {
            System.out.println("\n--- Course Details ---");
            System.out.println("Module: " + moduleName);
            System.out.println("Module Code: " + moduleCode);
            System.out.println("Tuition Fees: " + tuition + " UGX");
            System.out.println("Thanks for using VUPay");
        } else {
            System.out.println("\nWrong Module Code details");
        }

        input.close();
    }
}
