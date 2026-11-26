package NTRUEncrypt;

import java.security.SecureRandom;

import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.pqc.crypto.ntru.NTRUEncryptionPublicKeyParameters;
import org.bouncycastle.pqc.crypto.ntru.NTRUEncryptionPrivateKeyParameters;
public class NTRUKeyPairGenerator {
    public static void main(String[] args) {
        SecureRandom random = new SecureRandom();
        NTRUEncryptionParameters params = NTRUEncryptionParameters.APR2011_439;
        NTRUEncryptionKeyPairGenerator keyGen = new NTRUEncryptionKeyPairGenerator();
        keyGen.init(new NTRUEncryptionKeyGenerationParameters(random, params));

        AsymmetricCipherKeyPair keyPair = keyGen.generateKeyPair();
        NTRUEncryptionPublicKeyParameters publicKey = (NTRUEncryptionPublicKeyParameters) keyPair.getPublic();
        NTRUEncryptionPrivateKeyParameters privateKey = (NTRUEncryptionPrivateKeyParameters) keyPair.getPrivate();
    }
}
