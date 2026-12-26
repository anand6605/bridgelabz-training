import java.util.Scanner;

// Class to find the youngest and tallest among Amar, Akbar, and Anthony
class P06_YoungestAndTallest {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read ages of the three friends
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();
        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();
        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();

        // Read heights of the three friends
        System.out.print("Enter Amar's height: ");
        double amarHeight = input.nextDouble();
        System.out.print("Enter Akbar's height: ");
        double akbarHeight = input.nextDouble();
        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = input.nextDouble();

        // Find the youngest friend
        String youngestFriend;
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            youngestFriend = "Amar";
        } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            youngestFriend = "Akbar";
        } else {
            youngestFriend = "Anthony";
        }

        // Find the tallest friend
        String tallestFriend;
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            tallestFriend = "Amar";
        } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            tallestFriend = "Akbar";
        } else {
            tallestFriend = "Anthony";
        }

        // Display the results
        System.out.println("The youngest friend is: " + youngestFriend);
        System.out.println("The tallest friend is: " + tallestFriend);

        // Close Scanner stream
        input.close();
    }
}
