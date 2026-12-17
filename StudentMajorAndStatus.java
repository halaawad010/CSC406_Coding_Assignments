
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class StudentMajorAndStatus {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter two characters: ");
        String inputString = input.nextLine();


        if (inputString.length() != 2) {
            System.out.println("Invalid input: Please enter exactly two characters.");
            return;
        }

        char majorCode = inputString.charAt(0);
        char statusCode = inputString.charAt(1);

        String major = "";
        String status = "";


        switch (majorCode) {
            case 'M':
                major = "Mathematics";
                break;
            case 'C':
                major = "Computer Science";
                break;
            case 'I':
                major = "Information Technology";
                break;
            default:
                System.out.println("Invalid input: Wrong major code");
                return;
        }


        switch (statusCode) {
            case '1':
                status = "Freshman";
                break;
            case '2':
                status = "Sophomore";
                break;
            case '3':
                status = "Junior";
                break;
            case '4':
                status = "Senior";
                break;
            default:
                System.out.println("Invalid input: Wrong status code");
                return;
        }


        System.out.println(major + " " + status);
    }
}
