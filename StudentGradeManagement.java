import java.util.Scanner;

class Student {

    String name;
    int rollNumber;
    int[] marks = new int[3];
    int total;
    double average;
    char grade;
    String result;

    // Method to input student details
    void inputDetails(Scanner sc) {

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        rollNumber = sc.nextInt();

        // Input marks with validation
        for(int i = 0; i < 3; i++) {

            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();

            while(marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid Marks! Please enter between 0 and 100.");
                System.out.print("Re-enter marks for Subject " + (i + 1) + ": ");
                marks[i] = sc.nextInt();
            }
        }

        sc.nextLine(); // consume newline
    }

    // Method to calculate result
    void calculateResult() {

        total = 0;

        for(int i = 0; i < 3; i++) {
            total += marks[i];
        }

        average = total / 3.0;

        // Grade Calculation
        if(average >= 90) {
            grade = 'A';
            result = "Excellent";
        }

        else if(average >= 75) {
            grade = 'B';
            result = "Very Good";
        }

        else if(average >= 50) {
            grade = 'C';
            result = "Pass";
        }

        else {
            grade = 'F';
            result = "Fail";
        }
    }

    // Method to display report
    void displayReport() {

        System.out.println("\n======================================");
        System.out.println("          STUDENT REPORT CARD");
        System.out.println("======================================");

        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + rollNumber);

        System.out.println("\n----------- MARKS -----------");

        for(int i = 0; i < 3; i++) {
            System.out.println("Subject " + (i + 1) + " : " + marks[i]);
        }

        System.out.println("-----------------------------");

        System.out.println("Total Marks  : " + total + " / 300");
        System.out.println("Average      : " + average);

        System.out.println("Grade        : " + grade);
        System.out.println("Result       : " + result);

        // Performance Message
        if(grade == 'A') {
            System.out.println("Performance  : Outstanding Performance!");
        }

        else if(grade == 'B') {
            System.out.println("Performance  : Good Job!");
        }

        else if(grade == 'C') {
            System.out.println("Performance  : Needs Improvement.");
        }

        else {
            System.out.println("Performance  : Work Hard and Try Again.");
        }

        System.out.println("======================================");
    }
}

public class StudentGradeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("     STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("======================================");

        Student student = new Student();

        // Input
        student.inputDetails(sc);

        // Process
        student.calculateResult();

        // Output
        student.displayReport();

        System.out.println("\nThank You!");

        sc.close();
    }
}