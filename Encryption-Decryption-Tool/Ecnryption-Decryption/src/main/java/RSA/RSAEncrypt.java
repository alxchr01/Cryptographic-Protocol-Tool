package RSA;
import java.math.BigInteger;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;

public class RSAEncrypt {
    public static String encryptCmnd(String message, PublicKey publicKey) {
        StringBuilder ciphertextS = new StringBuilder();
        BigInteger[] ciphertextBI = encrypt(message, publicKey);
        for (int i = 0; i < ciphertextBI.length; i++) {
            ciphertextS.append(ciphertextBI[i].toString()).append(";");
        }
        if (ciphertextS.length() > 0 && ciphertextS.charAt(ciphertextS.length() - 1) == ';') {
            ciphertextS.setLength(ciphertextS.length() - 1);
        }
        return ciphertextS.toString();
    }

    private static BigInteger[] encrypt(String message, PublicKey publicKey) {
        char[] chars = message.toCharArray();
        int[] ascii = new int[chars.length];
        for (int i = 0; i < chars.length; i++) {
            ascii[i] = (int) chars[i];
        }
        BigInteger[] encrypted = new BigInteger[ascii.length];
        BigInteger exponent = ((RSAPublicKey) publicKey).getPublicExponent();
        BigInteger modulus = ((RSAPublicKey) publicKey).getModulus();

        for (int i = 0; i < ascii.length; i++) {
            encrypted[i] = BigInteger.valueOf(ascii[i]).modPow(exponent, modulus);
        }

        return encrypted;
    }

}
