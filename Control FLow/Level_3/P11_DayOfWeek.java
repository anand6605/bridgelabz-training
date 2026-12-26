// Class to compute the day of the week using command-line arguments (m, d, y)
class P11_DayOfWeek {
    public static void main(String[] args) {
        // Validate that three command-line arguments are provided
        if (args.length < 3) {
            System.out.println("Please provide month (m), day (d), and year (y) as command-line arguments.");
            return;
        }

        // Parse month, day, and year
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Apply Gregorian calendar formulas (integer division)
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;

        // Print output (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
        System.out.println(d0);
    }
}
