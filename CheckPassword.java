
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

public class CheckPassword {
    public static void main(String[] args) {
        // Prompt the user to enter a password
        java.util.Scanner input = new java.util.Scanner(System.in);
        System.out.print("Enter a string for password: ");
        String s = input.nextLine();

        if (isValidPassword(s)) {
            System.out.println("Valid Password");
        } else {
            System.out.println("Invalid Password");
        }
        input.close();
    }

    /** Check if a string is a valid password */
    public static boolean isValidPassword(String s) {
        // Check the length of the password
        if (s.length() < 8) {
            return false; // Must be at least 8 characters
        }

        int digitCount = 0; // Counter for digits

        // Check each character in the password
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            // Check if the character is a letter or a digit
            if (!Character.isLetter(ch) && !Character.isDigit(ch)) {
                return false; // Must consist of only letters and digits
            }
            // Count the number of digits
            if (Character.isDigit(ch)) {
                digitCount++;
            }
        }

        // Check if there are at least two digits
        return digitCount >= 2;
    }
}
