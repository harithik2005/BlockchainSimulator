package blockchain;

import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;


public class Transaction {
    private String sender;
    private String receiver;
    private double amount;
    private String signature;
    private String hash;

    
    public Transaction(String sender, String receiver, double amount, String signature, String hash) {
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.signature = signature;
        this.hash = hash;
    }


    public String getSender() {
        return sender;
    }

    

    public String getSignature() {
        return signature;
    }

    public String getHash() {
        return hash;
    }

    @Override
    public String toString() {
        return sender + " -> " + receiver + ": ₹" + amount;
    }
    
    public static String signData(String data, String base64PrivateKey) {
        try {
            byte[] keyBytes = Base64.getDecoder().decode(base64PrivateKey);
            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            PrivateKey privateKey = keyFactory.generatePrivate(keySpec);

            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initSign(privateKey);
            signature.update(data.getBytes());

            byte[] signedData = signature.sign();
            return Base64.getEncoder().encodeToString(signedData);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
