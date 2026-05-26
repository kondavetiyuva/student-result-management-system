import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    int marks1, marks2, marks3;
    int total;
    double percentage;
    char grade;
    String result;

    void inputDetails(Scanner sc) {

        System.out.print("Enter Roll Number: ");
        rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Marks in Subject 1: ");
        marks1 = sc.nextInt();

        System.out.print("Enter Marks in Subject 2: ");
        marks2 = sc.nextInt();

        System.out.print("Enter Marks in Subject 3: ");
        marks3 = sc.nextInt();
    }

    void calculateResult() {

        total = marks1 + marks2 + marks3;

        percentage = total / 3.0;

        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 75) {
            grade = 'B';
        } else if (percentage >= 60) {
            grade = 'C';
        } else if (percentage >= 35) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        if (marks1 >= 35 && marks2 >= 35 && marks3 >= 35) {
            result = "PASS";
        } else {
            result = "FAIL";
        }
    }

    void displayResult() {

        System.out.println("\n======================================");
        System.out.println("        STUDENT RESULT DETAILS        ");
        System.out.println("======================================");

        System.out.println("Roll Number      : " + rollNo);
        System.out.println("Student Name     : " + name);

        System.out.println("--------------------------------------");

        System.out.println("Subject 1 Marks  : " + marks1);
        System.out.println("Subject 2 Marks  : " + marks2);
        System.out.println("Subject 3 Marks  : " + marks3);

        System.out.println("--------------------------------------");

        System.out.println("Total Marks      : " + total);
        System.out.printf("Percentage       : %.2f%%\n", percentage);
        System.out.println("Grade            : " + grade);
        System.out.println("Final Result     : " + result);

        System.out.println("======================================");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("   STUDENT RESULT MANAGEMENT SYSTEM   ");
            System.out.println("======================================");

            Student s = new Student();

            s.inputDetails(sc);

            s.calculateResult();

            s.displayResult();

            System.out.println("\n1. Add Another Student");
            System.out.println("2. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

        } while (choice == 1);

        System.out.println("\nProject Exited Successfully.");

        sc.close();
    }
}