# Blockchain Simulator Project

This is a **Blockchain Simulator** project that I made as part of my internship at **Elevate Labs**. It demonstrates core blockchain features such as wallet generation, transaction signing using cryptography, and a visual blockchain explorer.

---

## 🔧 Technologies Used

- Java (Core, OOP, SHA-256, HTTP Server)
- HTML, CSS, JavaScript
- CryptoJS + Elliptic (Browser-based cryptography libraries)

---

## 📁 Project Structure

```
BlockchainSimulator/
├── src/
│   ├── app/
│   │   ├── Main.java
│   │   ├── SimpleHttpServer.java
│   │   └── WalletGenerator.java
│   ├── blockchain/
│   │   ├── Block.java
│   │   ├── Blockchain.java
│   │   ├── Transaction.java
│   │   └── TransactionRequest.java
│   ├── gui/
│   │   └── BlockchainExplorer.java
│   ├── utils/
│   │   └── FileUtil.java
│   └── wallet/
│       ├── SignatureUtil.java
│       └── Wallet.java
├── exported/
│   └── blockchain.json
├── images/
│   ├── background.jpg
│   └── background-6228127.jpg
├── lib/
│   ├── gson-2.10.1.jar
│   ├── json-20210307.jar
│   └── json-20220320.jar
├── output/
│   └── Blockchain_Simulator_Report.txt
├── extra.txt
├── index.html
├── README.md
├── script.js
└── style.css

## 🛠️ How to Set Up & Run

### 1. Prerequisites

- Java JDK 17+ installed
- Eclipse or IntelliJ IDE
- Modern browser (Chrome, Edge, Firefox)

### 2. Run Backend

- Open `SimpleHttpServer.java` in Eclipse or terminal.
- Compile and run the file.
- Ensure it runs on: `http://localhost:8080`

### 3. Launch Frontend

- Go to `frontend/` folder.
- Open `index.html` in a browser.

---

## 💻 How to Use

### ✅ Generate Wallet

1. Click **Generate Wallet**
2. Copy the public/private keys

### ✅ Sign a Transaction

1. Enter transaction text
2. Paste private key
3. Click **Sign Transaction**
4. Get signature output

### ✅ Explore Blockchain

1. Click **Upload JSON**
2. View blocks visually
3. Click a block to see full details in modal
4. Use search to filter by index or hash

---

## 🔗 API Endpoints

| Endpoint              | Method | Description                     |
|----------------------|--------|---------------------------------|
| `/generate-wallet`   | GET    | Returns public/private key pair|
| `/sign-transaction`  | POST   | Signs given data with key      |

---

## 🧠 Credits

This project was developed by me during my internship with **Elevate Labs**.