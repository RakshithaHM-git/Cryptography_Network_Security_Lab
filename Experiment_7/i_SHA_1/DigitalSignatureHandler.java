import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;

public class DigitalSignatureHandler {

    private final String ENCRYPTION_ALGORITHM = "DSA";
    private final String PROVIDER = "SUN";
    private final String SIGNATURE_ALGORITHM = "SHA1withDSA";
    private final int KEY_SIZE = 1024;

    private final String DOC_TO_BE_SIGNED = "info.txt";
    private final String SIGNATURE_FILE = "info.signature.sha1.dsa";
    private final String PUBLIC_KEY_FILE = "info.public.key";

    private PrivateKey privateKey;
    private PublicKey publicKey;

    private void generateKeys() {

        try {

            KeyPairGenerator keyGen =
                KeyPairGenerator.getInstance(
                    ENCRYPTION_ALGORITHM,
                    PROVIDER
                );

            keyGen.initialize(
                KEY_SIZE,
                SecureRandom.getInstance("SHA1PRNG", PROVIDER)
            );

            KeyPair keyPair = keyGen.generateKeyPair();

            privateKey = keyPair.getPrivate();
            publicKey = keyPair.getPublic();

            savePublicKey();

        } catch (NoSuchAlgorithmException |
                 NoSuchProviderException e) {

            System.err.println(
                "Either the algorithm or the provider is wrong!"
            );

            e.printStackTrace();
        }
    }

    private void savePublicKey() {

        FileOutputStream keyfos = null;

        try {

            keyfos = new FileOutputStream(PUBLIC_KEY_FILE);

            keyfos.write(publicKey.getEncoded());

        } catch (IOException e) {

            System.err.println(
                "File not found/could not write - "
                + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            if (keyfos != null) {

                try {

                    keyfos.close();

                } catch (IOException e) {

                    System.err.println(
                        "File not found/could not be closed - "
                        + e.getMessage()
                    );

                    e.printStackTrace();
                }
            }
        }
    }

    private void readPublicKey() {

        FileInputStream keyfis = null;

        try {

            keyfis = new FileInputStream(PUBLIC_KEY_FILE);

            byte[] encKey = new byte[keyfis.available()];

            keyfis.read(encKey);

            X509EncodedKeySpec pubKeySpec =
                new X509EncodedKeySpec(encKey);

            KeyFactory keyFactory =
                KeyFactory.getInstance(
                    ENCRYPTION_ALGORITHM,
                    PROVIDER
                );

            publicKey =
                keyFactory.generatePublic(pubKeySpec);

        } catch (IOException e) {

            System.err.println(
                "File not found/could not read - "
                + e.getMessage()
            );

            e.printStackTrace();

        } catch (NoSuchAlgorithmException |
                 NoSuchProviderException e) {

            System.err.println(
                "Either the algorithm or the provider is wrong!"
            );

            e.printStackTrace();

        } catch (InvalidKeySpecException e) {

            System.err.println(
                "Invalid Key Spec - " + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            if (keyfis != null) {

                try {

                    keyfis.close();

                } catch (IOException e) {

                    System.err.println(
                        "File not found/could not be closed - "
                        + e.getMessage()
                    );

                    e.printStackTrace();
                }
            }
        }
    }

    private void updateSignature(Signature signature) {

        BufferedInputStream bufin = null;

        try {

            FileInputStream fis =
                new FileInputStream(
                    new File(DOC_TO_BE_SIGNED)
                );

            bufin = new BufferedInputStream(fis);

            byte[] buffer = new byte[1024];

            int len;

            while ((len = bufin.read(buffer)) >= 0) {

                signature.update(buffer, 0, len);
            }

        } catch (SignatureException e) {

            System.err.println(
                "Signature Error - " + e.getMessage()
            );

            e.printStackTrace();

        } catch (IOException e) {

            System.err.println(
                "Document not found/could not be read - "
                + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            if (bufin != null) {

                try {

                    bufin.close();

                } catch (IOException e) {

                    System.err.println(
                        "Document not found/could not be closed - "
                        + e.getMessage()
                    );

                    e.printStackTrace();
                }
            }
        }
    }

    private void saveSignature(byte[] signature) {

        FileOutputStream sigfos = null;

        try {

            sigfos = new FileOutputStream(SIGNATURE_FILE);

            sigfos.write(signature);

        } catch (IOException e) {

            System.err.println(
                "File not found/could not write - "
                + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            if (sigfos != null) {

                try {

                    sigfos.close();

                } catch (IOException e) {

                    System.err.println(
                        "File not found/could not be closed - "
                        + e.getMessage()
                    );

                    e.printStackTrace();
                }
            }
        }
    }

    private byte[] readSignature() {

        FileInputStream sigfis = null;

        try {

            sigfis = new FileInputStream(SIGNATURE_FILE);

            byte[] signature =
                new byte[sigfis.available()];

            sigfis.read(signature);

            return signature;

        } catch (IOException e) {

            System.err.println(
                "Signature File not found/could not read - "
                + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            if (sigfis != null) {

                try {

                    sigfis.close();

                } catch (IOException e) {

                    System.err.println(
                        "Signature File not found/could not be closed - "
                        + e.getMessage()
                    );

                    e.printStackTrace();
                }
            }
        }

        return null;
    }

    public void signDocument() {

        generateKeys();

        try {

            Signature signature =
                Signature.getInstance(
                    SIGNATURE_ALGORITHM,
                    PROVIDER
                );

            signature.initSign(privateKey);

            updateSignature(signature);

            byte[] sign = signature.sign();

            if (sign != null) {

                saveSignature(sign);
            }

        } catch (NoSuchAlgorithmException |
                 NoSuchProviderException e) {

            System.err.println(
                "Either the algorithm or the provider is wrong!"
            );

            e.printStackTrace();

        } catch (SignatureException e) {

            System.err.println(
                "Signature Error - " + e.getMessage()
            );

            e.printStackTrace();

        } catch (InvalidKeyException e) {

            System.err.println(
                "Invalid Key - " + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    public void verifyDocument() {

        readPublicKey();

        byte[] sign = readSignature();

        if (sign != null) {

            try {

                Signature signature =
                    Signature.getInstance(
                        SIGNATURE_ALGORITHM,
                        PROVIDER
                    );

                signature.initVerify(publicKey);

                updateSignature(signature);

                boolean result = signature.verify(sign);

                if (result) {

                    System.out.println(
                        "Signature Verification is Successful!"
                    );

                } else {

                    System.out.println(
                        "Signature Verification is Failed"
                    );
                }

            } catch (NoSuchAlgorithmException |
                     NoSuchProviderException e) {

                System.err.println(
                    "Either the algorithm or the provider is wrong!"
                );

                e.printStackTrace();

            } catch (SignatureException e) {

                System.err.println(
                    "Signature Error - " + e.getMessage()
                );

                e.printStackTrace();

            } catch (InvalidKeyException e) {

                System.err.println(
                    "Invalid Key - " + e.getMessage()
                );

                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {

        DigitalSignatureHandler signatureHandler =
            new DigitalSignatureHandler();

        signatureHandler.signDocument();
        signatureHandler.verifyDocument();
    }
}