import java.io.FileInputStream;
import java.security.PublicKey;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

public class VerSig {

    public static void main(String[] args) {

        String fileName = "info.txt";

        try {
            // Read the public key
            FileInputStream keyfis =
                    new FileInputStream("suepublickey");

            byte[] encKey = new byte[keyfis.available()];
            keyfis.read(encKey);
            keyfis.close();

            // Reconstruct the public key
            X509EncodedKeySpec pubKeySpec =
                    new X509EncodedKeySpec(encKey);

            KeyFactory keyFactory =
                    KeyFactory.getInstance("DSA");

            PublicKey publicKey =
                    keyFactory.generatePublic(pubKeySpec);

            // Read the signature
            FileInputStream sigfis =
                    new FileInputStream("signature");

            byte[] sigToVerify =
                    new byte[sigfis.available()];

            sigfis.read(sigToVerify);
            sigfis.close();

            // Initialize verification
            Signature sig =
                    Signature.getInstance("SHA1withDSA");

            sig.initVerify(publicKey);

            // Read the original document
            FileInputStream datafis =
                    new FileInputStream(fileName);

            byte[] buffer = new byte[1024];
            int len;

            while ((len = datafis.read(buffer)) != -1) {
                sig.update(buffer, 0, len);
            }

            datafis.close();

            // Verify signature
            boolean verifies =
                    sig.verify(sigToVerify);

            System.out.println(
                    "Signature verifies: " + verifies);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}