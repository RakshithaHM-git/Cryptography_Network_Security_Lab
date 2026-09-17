import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;

public class GenSig {

    public static void main(String[] args) {

        String fileName = "info.txt";

        try {
            // Generate DSA key pair
            KeyPairGenerator keyGen =
                    KeyPairGenerator.getInstance("DSA");

            keyGen.initialize(1024);

            KeyPair keyPair = keyGen.generateKeyPair();

            PrivateKey privateKey = keyPair.getPrivate();
            PublicKey publicKey = keyPair.getPublic();

            // Create digital signature
            Signature dsa =
                    Signature.getInstance("SHA1withDSA");

            dsa.initSign(privateKey);

            // Read the file to be signed
            FileInputStream fis =
                    new FileInputStream(fileName);

            byte[] buffer = new byte[1024];
            int len;

            while ((len = fis.read(buffer)) != -1) {
                dsa.update(buffer, 0, len);
            }

            fis.close();

            // Generate signature
            byte[] realSig = dsa.sign();

            // Save public key
            FileOutputStream keyfos =
                    new FileOutputStream("suepublickey");

            keyfos.write(publicKey.getEncoded());
            keyfos.close();

            // Save signature
            FileOutputStream sigfos =
                    new FileOutputStream("signature");

            sigfos.write(realSig);
            sigfos.close();

            System.out.println("The data is signed successfully.");
            System.out.println("Public key saved in: suepublickey");
            System.out.println("Signature saved in: signature");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}