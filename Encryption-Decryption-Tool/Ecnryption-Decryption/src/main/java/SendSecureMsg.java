import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Scanner;

import org.bouncycastle.jcajce.provider.asymmetric.RSA;

import RSA.RSADecrypt;
import RSA.RSAEncrypt;
import RSA.RSAKeyPairGenerator;

import ECC.ECCDecrypt;
import ECC.ECCEncrypt;
import ECC.ECCKeyPairGenerator;

public class SendSecureMsg {
    public static void main(String[] args) {
        
        PublicKey publicKey = null;
        PrivateKey privateKey = null;

        Scanner sc = new Scanner(System.in);

        boolean validAlgorithm = false;
        String encryptionAlgorithm = "";

        while (!validAlgorithm) {
            System.out.println("Insert the encryption algorithm you want to use(RSA, ECC): ");
            encryptionAlgorithm = sc.nextLine();
            validAlgorithm      = encryptionAlgorithm.equals("RSA") || encryptionAlgorithm.equals("ECC");
            if (!validAlgorithm) {
                System.out.println("Invalid algorithm. Please insert a valid algorithm(RSA, ECC).");
            } else {
                validAlgorithm = true;
            }
        }

        System.out.println("Insert message to encrypt: ");
        String messageToEncrypt = sc.nextLine();

        if(encryptionAlgorithm.equals("RSA")){
            CryptographyInfo RSAinfo = new CryptographyInfo(publicKey, privateKey, messageToEncrypt);
            runRSA(RSAinfo);
                        
        } else if(encryptionAlgorithm.equals("ECC")){
            CryptographyInfo ECCinfo = new CryptographyInfo(publicKey, privateKey, messageToEncrypt);
            runECC(ECCinfo);
        }
        sc.close();
    }

    private static void runECC(CryptographyInfo ECCinfo) {
        try {
            ECCKeyPairGenerator keyPairGenerator = new ECCKeyPairGenerator(256);
            ECCinfo.PublicKey = keyPairGenerator.getPublicKey();
            ECCinfo.PrivateKey = keyPairGenerator.getPrivateKey();
        } catch (Exception e) {
            e.printStackTrace();
        }

        String ciphertextS = "";
        try {
            ciphertextS = ECCEncrypt.encrypt(ECCinfo.messageToEncrypt, ECCinfo.PublicKey);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.print("Encrypted message: " + ciphertextS + "\n");

        String messageDecrypted = "";
        try {
            messageDecrypted = ECCDecrypt.decrypt(ciphertextS, ECCinfo.PrivateKey);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.print("Decrypted message: " + messageDecrypted + "\n");
    }
    
    private static void runRSA(CryptographyInfo RSAinfo) {
        try {
            RSAKeyPairGenerator keyPairGenerator    = new RSAKeyPairGenerator(4096);
            RSAinfo.PublicKey   = keyPairGenerator.getPublicKey();
            RSAinfo.PrivateKey  = keyPairGenerator.getPrivateKey();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        String ciphertext   = RSAEncrypt.encryptCmnd(RSAinfo.messageToEncrypt, RSAinfo.PublicKey);
        
        System.out.print("Encrypted message: " + ciphertext + "\n");
        
        String ciphertextS  = ciphertext;
        
        String[] parts = ciphertextS.split(";");
        BigInteger[] ciphertextBI = new BigInteger[parts.length];
        
        for (int i = 0; i < parts.length; i++) {
            ciphertextBI[i] = new BigInteger(parts[i]);
        }
        
        String messageDecrypted = RSADecrypt.decryptCmnd(ciphertextBI, RSAinfo.PrivateKey);
        
        System.out.print("Decrypted message: " + messageDecrypted + "\n");
    }   
}               