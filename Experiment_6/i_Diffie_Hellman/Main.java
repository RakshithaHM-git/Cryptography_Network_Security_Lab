

import java.util.*;
import java.math.BigInteger;

public class Main {

    final static BigInteger one = new BigInteger("1");

    public static void main(String args[]) {

        Scanner stdin = new Scanner(System.in);

        BigInteger p;

        // Get a start spot to pick a prime from the user.
        System.out.println("Enter the approximate value of p you want.");

        String ans = stdin.next();

        p = getNextPrime(ans);

        System.out.println("Your prime is " + p + ".");

        // Get the base for exponentiation from the user.
        System.out.println("Now, enter a number in between 2 and p-1.");

        BigInteger g = new BigInteger(stdin.next());

        // Get A's secret number.
        System.out.println("Person A: enter your secret number now.");

        BigInteger a = new BigInteger(stdin.next());

        // Make A's calculation.
        BigInteger resulta = g.modPow(a, p);

        // This value will be sent from A to B.
        System.out.println("Person A sends to person B " + resulta + ".");

        // Get B's secret number.
        System.out.println("Person B: enter your secret number now.");

        BigInteger b = new BigInteger(stdin.next());

        // Make B's calculation.
        BigInteger resultb = g.modPow(b, p);

        // This value will be sent from B to A.
        System.out.println("Person B sends to person A " + resultb + ".");

        // Calculate the shared secret key.
        BigInteger KeyACalculates = resultb.modPow(a, p);

        BigInteger KeyBCalculates = resulta.modPow(b, p);

        // Print the key calculated by A.
        System.out.println(
            "A takes " + resultb +
            " raises it to the power " + a +
            " mod " + p
        );

        System.out.println(
            "The Key A calculates is " +
            KeyACalculates + "."
        );

        // Print the key calculated by B.
        System.out.println(
            "B takes " + resulta +
            " raises it to the power " + b +
            " mod " + p
        );

        System.out.println(
            "The Key B calculates is " +
            KeyBCalculates + "."
        );

        stdin.close();
    }

    public static BigInteger getNextPrime(String ans) {

        BigInteger test = new BigInteger(ans);

        while (!test.isProbablePrime(99)) {
            test = test.add(one);
        }

        return test;
    }
}