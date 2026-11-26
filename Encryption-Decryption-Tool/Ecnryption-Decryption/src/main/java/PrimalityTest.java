import java.math.BigInteger;
import java.util.Scanner;

public class PrimalityTest {
    public static void main(String[] args) throws Exception {
        BigInteger numberToTest = BigInteger.ZERO;
        Scanner sc = new Scanner(System.in);

        numberToTest = getNumberToTest(sc, numberToTest);

        if (isPrime(numberToTest)) {
                    System.out.println(numberToTest + " is a prime number");
                } else {
                    System.out.println(numberToTest + " is not a prime number");
                    System.out.println(nextPrime(numberToTest) + " is the next prime number");
                }
        
        sc.close();               
    }       
                    
    private static BigInteger getNumberToTest(Scanner sc, BigInteger numberToTest) {
        System.out.println("Insert integer number for prime testing: ");
        try {
            numberToTest = sc.nextBigInteger();
        } catch (Exception e) {
            System.out.println("Not an integer");
            sc.next();
            getNumberToTest(sc, numberToTest);
        }
        return numberToTest;
    }

    private static BigInteger sqrt(BigInteger number) {
        BigInteger x0 = number;
        BigInteger x1 = number.shiftRight(1);

        while (x1.compareTo(x0) < 0) {
            x0 = x1;
            x1 = number.divide(x0).add(x0).shiftRight(1);
        }

        return x0;
    }

    private static boolean isPrime(BigInteger numberToTest) {
        for (BigInteger i = BigInteger.valueOf(2); i.compareTo(sqrt(numberToTest)) <= 0; i = i.add(BigInteger.ONE)) {
            if(numberToTest.mod(i).equals(BigInteger.ZERO)) {
            System.out.println("Divisible by: " + i);
            return false;
            }
        }
        return true;
    }

    private static String nextPrime(BigInteger numberToTest) {
        BigInteger nextPrime = numberToTest.add(BigInteger.ONE);
        while (!isPrime(nextPrime)) {
            System.out.println("Calculating next prime number after " + numberToTest + "...");
            nextPrime = nextPrime.add(BigInteger.ONE);
        }
        return nextPrime.toString();
    }
}
