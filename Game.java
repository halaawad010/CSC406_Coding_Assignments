
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class ScissorRockPaper {
    public static void main(String[] args) {
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Generate a random number for the computer (0, 1, or 2)
        int computerChoice = (int)(Math.random() * 3);

        // Prompt the user to enter a number (0, 1, or 2)
        System.out.print("scissor (0), rock (1), paper (2): ");
        int userChoice = input.nextInt();

        // Determine the choices of the user and the computer
        String[] choices = {"scissor", "rock", "paper"};

        System.out.println("The computer is " + choices[computerChoice] + ". You are " + choices[userChoice] + ".");

        // Check the results
        if (computerChoice == userChoice) {
            System.out.println("It is a draw");
        } else if ((userChoice == 0 && computerChoice == 2) || // User: scissor, Computer: paper
                   (userChoice == 1 && computerChoice == 0) || // User: rock, Computer: scissor
                   (userChoice == 2 && computerChoice == 1)) { // User: paper, Computer: rock
            System.out.println("You won");
        } else {
            System.out.println("You lost");
        }
    }
}
