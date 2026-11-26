package RSA;
import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.interfaces.RSAPrivateKey;

public class RSADecrypt {

    public static String decryptCmnd(BigInteger[] message, PrivateKey privateKey) {
        String ciphertextS = "";
        char[] ciphertextCh = decrypt(message, privateKey);
        for (char ch: ciphertextCh) {
            ciphertextS += ch;
        }
        return ciphertextS;
    }

    private static char[] decrypt(BigInteger[] ciphertext, PrivateKey privateKey) {
        BigInteger exponent = ((RSAPrivateKey) privateKey).getPrivateExponent();
        BigInteger modulus = ((RSAPrivateKey) privateKey).getModulus();
        char[] decrypted = new char[ciphertext.length];

        for (int i = 0; i < ciphertext.length; i++) {
            decrypted[i] = (char) ciphertext[i].modPow(exponent, modulus).intValue();
        }

        return decrypted;
    }
}
