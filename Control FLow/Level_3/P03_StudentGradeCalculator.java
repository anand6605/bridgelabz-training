import java.util.Scanner;

// Class to compute percentage, grade, and remarks for 3 subjects
class P03_StudentGradeCalculator {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read marks for Physics, Chemistry, and Maths
        System.out.print("Enter Physics marks: ");
        double physics = input.nextDouble();
        System.out.print("Enter Chemistry marks: ");
        double chemistry = input.nextDouble();
        System.out.print("Enter Maths marks: ");
        double maths = input.nextDouble();

        // Compute average mark (percentage)
        double average = (physics + chemistry + maths) / 3.0;

        // Determine grade and remarks based on guidelines
        String grade;
        String remarks;
        if (average >= 80) {
            grade = "A";
            remarks = "(Level 4, above agency-normalized standards)";
        } else if (average >= 70) {
            grade = "B";
            remarks = "(Level 3, at agency-normalized standards)";
        } else if (average >= 60) {
            grade = "C";
            remarks = "(Level 2, below, but approaching agency-normalized standards)";
        } else if (average >= 50) {
            grade = "D";
            remarks = "(Level 1, well below agency-normalized standards)";
        } else if (average >= 40) {
            grade = "E";
            remarks = "(Level 1-, too below agency-normalized standards)";
        } else {
            grade = "R";
            remarks = "(Remedial standards)";
        }

        // Display average mark, grade, and remarks
        System.out.printf("Average Mark: %.2f%%%n", average);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        // Close Scanner stream
        input.close();
    }
}
