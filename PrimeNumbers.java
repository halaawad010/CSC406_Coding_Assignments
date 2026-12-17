
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

public class PrimeNumbers {
    public static void main(String[] args) {
        final int NUMBER_OF_PRIMES = 50;
        int count = 0;
        int number = 2;

        System.out.println("The first " + NUMBER_OF_PRIMES + " prime numbers are:");


        while (count < NUMBER_OF_PRIMES) {
            if (isPrime(number)) {

                System.out.print(number + " ");
                count++;


                if (count % 10 == 0) {
                    System.out.println();
                }
            }
            number++;
        }
    }


    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
