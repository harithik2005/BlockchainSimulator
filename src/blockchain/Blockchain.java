package blockchain;

import java.util.ArrayList;
import java.util.List;

public class Blockchain {
    private List<Block> chain;
    private int difficulty;

    public Blockchain(int difficulty) {
        this.difficulty = difficulty;
        this.chain = new ArrayList<>();
        // Create genesis block
        chain.add(createGenesisBlock());
    }
    
    public List<Block> getBlocks() {
        return chain;
    }
 

    private Block createGenesisBlock() {
        Block genesis = new Block("0");
        genesis.mineBlock(difficulty);
        return genesis;
    }

    public Block getLatestBlock() {
        return chain.get(chain.size() - 1);
    }

    public void addBlock(Block newBlock) {
        newBlock.mineBlock(difficulty);
        chain.add(newBlock);
    }

    public boolean isChainValid() {
        for (int i = 1; i < chain.size(); i++) {
            Block current = chain.get(i);
            Block previous = chain.get(i - 1);

            if (!current.getHash().equals(current.calculateHash())) {
                System.out.println("❌ Current hash not equal to calculated hash");
                return false;
            }

            if (!current.getPreviousHash().equals(previous.getHash())) {
                System.out.println("❌ Previous hash doesn't match");
                return false;
            }
        }
        return true;
    }

    public List<Block> getChain() {
        return chain;
    }
}
