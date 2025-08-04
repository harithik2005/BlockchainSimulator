package blockchain;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.nio.charset.StandardCharsets;

public class Block {
    private String previousHash;
    private String hash;
    private long timestamp;
    private List<String> transactions;
    private int nonce;
    private String data;


    public Block(String previousHash) {
        this.previousHash = previousHash;
        this.timestamp = System.currentTimeMillis();
        this.transactions = new ArrayList<>();
        this.hash = calculateHash();
    }

    public String calculateHash() {
        try {
            String dataToHash = previousHash + timestamp + transactions.toString() + nonce;
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(dataToHash.getBytes(StandardCharsets.UTF_8));

            StringBuilder buffer = new StringBuilder();
            for (byte b : hashBytes) {
                buffer.append(String.format("%02x", b));
            }
            return buffer.toString();
        } catch (Exception e) {
            throw new RuntimeException("Error calculating hash", e);
        }
    }

    public void mineBlock(int difficulty) {
        String target = "0".repeat(difficulty);
        while (!hash.startsWith(target)) {
            nonce++;
            hash = calculateHash();
        }
        System.out.println("✅ Block mined: " + hash);
    }

    public void addTransaction(String transactionData) {
        transactions.add(transactionData);
        hash = calculateHash();
    }

    // Getters
    public String getHash() {
        return hash;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    public List<String> getTransactions() {
        return transactions;
    }

    public long getTimestamp() {
        return timestamp;
    }
    
    public String getData() {
        return this.data;
    }
    
    public int getNonce() {
        return this.nonce;
    }


}
