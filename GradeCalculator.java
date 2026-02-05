import java.util.Scanner;

/*
 This program calculates the average of three test scores
 and prints the corresponding letter grade.
*/

public class GradeCalculator {
    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Ask the user for the first test score
        System.out.println("Enter the first test score:");
        double score1 = input.nextDouble();

        // Ask the user for the second test score
        System.out.println("Enter the second test score:");
        double score2 = input.nextDouble();

        // Ask the user for the third test score
        System.out.println("Enter the third test score:");
        double score3 = input.nextDouble();

        // Calculate the average
        double average = (score1 + score2 + score3) / 3;

        // Variable to store letter grade
        String grade;

        // Determine the grade using conditions
        if (average >= 90) {
            grade = "A";
        } else if (average >= 80) {
            grade = "B";
        } else if (average >= 70) {
            grade = "C";
        } else if (average >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Display results
        System.out.println("Average Score: " + average);
        System.out.println("Final Grade: " + grade);

        // Close scanner
        input.close();
    }
}
