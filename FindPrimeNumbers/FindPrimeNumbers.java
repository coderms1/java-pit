public class FindPrimeNumbers
{
    // isPrime checks whether n is a prime number
    // 1. Copy your isPrime method here
    public static boolean isPrime(int n)
    {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {

            if (n % i == 0) {
                return false;
            }
        }
        // Add a loop from 2 to n-1 or Math.sqrt(n)
        //   if n is divisible by the loop variable i
        //        return false

        // if no divisor found after loop, return true
        return true;
    }

    // It should have a loop from 2 to n-1 or Math.sqrt(n)
    //   if n is divisible by the loop variable i
    //        return false



    // if no divisor found after loop, return true

    // 2. Complete findPrimes to print and return
    // the number of prime numbers between num1 and num2
    public static int findPrimes(int num1, int num2)
    {
        int count = 0;
        for (int i = num1; i <= num2; i++) {
            if (isPrime(i)) {
                System.out.println(i);
                count++;
            }
        }
        // Add a loop from num1 to num2 to check
        // if each number is prime using isPrime
        // If it is prime, print it and increment count


        return count;
    }

    public static void main(String[] args)
    {
        System.out.println("There are " + findPrimes(2, 100) + " prime numbers between 2 and 100.");
        // You may see the grader's test runs in the output.
    }
}
