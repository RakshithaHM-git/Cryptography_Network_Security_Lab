import java.math.BigInteger;

public class DSASimulation {

    public static void main(String[] args) {

        System.out.println("simulation of Digital Signature Algorithm");

        // Global public key components
        BigInteger p = new BigInteger("10601");
        BigInteger q = new BigInteger("53");
        BigInteger g = new BigInteger("3848");

        System.out.println();
        System.out.println("global public key components are:");
        System.out.println("p is: " + p);
        System.out.println("q is: " + q);
        System.out.println("g is: " + g);

        // Secret information
        BigInteger x = new BigInteger("48");
        BigInteger k = new BigInteger("25");

        // Public key y = g^x mod p
        BigInteger y = g.modPow(x, p);

        // Hash value
        BigInteger h = new BigInteger("8794");

        System.out.println();
        System.out.println("secret information are:");
        System.out.println("x (private) is: " + x);
        System.out.println("k (secret) is: " + k);
        System.out.println("y (public) is: " + y);
        System.out.println("h (rndhash) is: " + h);

        // Generate digital signature
        BigInteger r =
                g.modPow(k, p).mod(q);

        BigInteger kInverse =
                k.modInverse(q);

        BigInteger s =
                kInverse.multiply(
                        h.add(x.multiply(r))
                ).mod(q);

        System.out.println();
        System.out.println("generating digital signature:");
        System.out.println("r is : " + r);
        System.out.println("s is : " + s);

        // Verification
        BigInteger w = s.modInverse(q);

        BigInteger u1 =
                h.multiply(w).mod(q);

        BigInteger u2 =
                r.multiply(w).mod(q);

        BigInteger v =
                g.modPow(u1, p)
                 .multiply(y.modPow(u2, p))
                 .mod(p)
                 .mod(q);

        System.out.println();
        System.out.println("verifying digital signature (checkpoints):");
        System.out.println("w  is : " + w);
        System.out.println("u1 is : " + u1);
        System.out.println("u2 is : " + u2);
        System.out.println("v  is : " + v);

        if (v.equals(r)) {
            System.out.println();
            System.out.println("success: digital signature is verified!");
            System.out.println(v);
        } else {
            System.out.println();
            System.out.println("failure: digital signature is not verified!");
        }
    }
}