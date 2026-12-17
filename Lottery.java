
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

import java.util.Scanner;

public class Lottery {

        public static void main(String[] args) {

                Scanner input = new Scanner(System.in);
                int lotteryNum = (int)(Math.random() * 100);

                System.out.print("Enter lottery number (Two digits): ");
                int uNum = input.nextInt();


                if (uNum < 0 || uNum > 99) {
                        System.out.println("Invalid input. Please enter a two-digit number.");
                        System.exit(0);
                }


                int lotteryNum1 = lotteryNum / 10;
                int lotteryNum2 = lotteryNum % 10;

                int userNum1 = uNum / 10;
                int userNum2 = uNum % 10;


                if (uNum == lotteryNum) {
                        System.out.println("Exact match: you win $10,000");
                }

                else if (lotteryNum1 == userNum2 && userNum1 == lotteryNum2) {
                        System.out.println("Match digits: you win $3,000");
                }

                else if (lotteryNum1 == userNum1 || lotteryNum1 == userNum2 || lotteryNum2 == userNum1 || lotteryNum2 == userNum2) {
                        System.out.println("Match one digit: you win $1,000");
                }

                else {
                        System.out.println("Sorry: no match");
                }


                System.out.printf("The lottery number is %02d\n", lotteryNum);
                input.close();
        }
}
