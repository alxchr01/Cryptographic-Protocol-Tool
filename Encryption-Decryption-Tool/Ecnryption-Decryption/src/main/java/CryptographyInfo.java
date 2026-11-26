import java.security.PrivateKey;
import java.security.PublicKey;

public class CryptographyInfo {
    public PublicKey PublicKey;
    public PrivateKey PrivateKey;
    public String messageToEncrypt;

    public CryptographyInfo(PublicKey rsaPublicKey, PrivateKey rsaPrivateKey, String messageToEncrypt) {
        this.PublicKey = rsaPublicKey;
        this.PrivateKey = rsaPrivateKey;
        this.messageToEncrypt = messageToEncrypt;
    }
}
