package utils;

import blockchain.Blockchain;
import blockchain.Block;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;

public class FileUtil {

    public static void exportBlockchainToJson(Blockchain blockchain, String filename) {
        JSONArray jsonChain = new JSONArray();

        for (Block block : blockchain.getChain()) {
            JSONObject jsonBlock = new JSONObject();
            jsonBlock.put("index", blockchain.getChain().indexOf(block));
            jsonBlock.put("timestamp", block.getTimestamp());
            jsonBlock.put("previousHash", block.getPreviousHash());
            jsonBlock.put("hash", block.getHash());
            jsonBlock.put("data", block.getData());
            jsonBlock.put("nonce", block.getNonce());
            jsonChain.put(jsonBlock);
        }

        try (FileWriter file = new FileWriter("output/" + filename)) {
            file.write(jsonChain.toString(4)); // pretty print with 4-space indent
            System.out.println("✅ Blockchain exported to output/" + filename);
        } catch (IOException e) {
            System.out.println("❌ Error writing JSON file: " + e.getMessage());
        }
    }
}
