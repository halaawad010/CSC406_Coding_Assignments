
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

public class CountLetters {
    public static void main(String[] args) {
        // Prompt the user to enter a string
        java.util.Scanner input = new java.util.Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = input.nextLine();

        System.out.println("The number of letters is " + countLetters(s));
        input.close();
    }

    public static int countLetters(String s) {
        int count = 0; // Initialize a counter for letters

        // Loop through each character in the string
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            // Check if the character is a letter
            if (Character.isLetter(ch)) {
                count++; // Increment the count
            }
        }
        return count; // Return the total count of letters
    }
}
