
// Name: Hala Awad, ID: 0621038, Email: hhawad@cn.edu

public class PrimeNumberMethod {
    public static void main(String[] args) {
        System.out.println("The first 50 prime numbers are \n");
        printPrimeNumbers(50);
    }

    /** Print the first n prime numbers */
    public static void printPrimeNumbers(int numberOfPrimes) {
        int count = 0; // Count of prime numbers found
        int number = 2; // Starting number to check for primality

        // Continue until we have found the desired number of primes
        while (count < numberOfPrimes) {
            if (isPrime(number)) {
                System.out.print(number + " "); // Print the prime number
                count++; // Increment the count of prime numbers
                // Print a new line every 10 primes for better readability
                if (count % 10 == 0) {
                    System.out.println();
                }
            }
            number++; // Check the next number
        }
    }

    /** Check whether number is prime */
    public static boolean isPrime(int number) {
        if (number <= 1) return false; // 0 and 1 are not prime numbers

        // Check for factors from 2 to the square root of number
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false; // number is not prime if divisible by i
            }
        }
        return true; // number is prime
    }
}
