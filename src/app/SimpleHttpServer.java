package app;

import blockchain.Transaction;
import blockchain.TransactionRequest;
import wallet.Wallet;
import wallet.SignatureUtil;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.net.InetSocketAddress;

public class SimpleHttpServer {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/generate-wallet", new GenerateWalletHandler());
        server.createContext("/sign-transaction", new SignTransactionHandler());

        server.setExecutor(null); // default executor
        server.start();
        System.out.println("✅ Java backend running at http://localhost:8080");
    }

    // 🪪 Generate Wallet Handler
    static class GenerateWalletHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            setCORS(exchange);

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                Wallet wallet = Wallet.generate();
                String response = "{ \"publicKey\": \"" + wallet.getPublicKeyBase64() +
                                  "\", \"privateKey\": \"" + wallet.getPrivateKeyBase64() + "\" }";
                byte[] bytes = response.getBytes();

                exchange.sendResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            }
        }
    }

    // ✅ Full Sign Transaction Handler (Final Version)
    static class SignTransactionHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            setCORS(exchange);

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                String requestBody = readRequestBody(exchange);
                Gson gson = new Gson();

                try {
                    TransactionRequest txRequest = gson.fromJson(requestBody, TransactionRequest.class);

                    // Step 1: Prepare data to sign
                    String data = txRequest.getFrom() + txRequest.getTo() + txRequest.getAmount();

                    // Step 2: Sign the transaction
                    String signature = SignatureUtil.sign(data, txRequest.getPrivateKey());

                    // Step 3: Create transaction hash
                    String hash = Wallet.hashTransaction(data);

                    // Step 4: Construct transaction object
                    Transaction tx = new Transaction(
                        txRequest.getFrom(),
                        txRequest.getTo(),
                        txRequest.getAmount(),
                        signature,
                        hash
                    );

                    // Step 5: Send JSON response
                    String jsonResponse = gson.toJson(tx);
                    byte[] bytes = jsonResponse.getBytes();
                    exchange.sendResponseHeaders(200, bytes.length);
                    exchange.getResponseBody().write(bytes);
                    exchange.getResponseBody().close();

                } catch (Exception e) {
                    String error = "{ \"error\": \"Failed to sign transaction.\" }";
                    exchange.sendResponseHeaders(500, error.length());
                    exchange.getResponseBody().write(error.getBytes());
                    exchange.getResponseBody().close();
                }
            }
        }
    }

    // 🌐 Add CORS Headers
    private static void setCORS(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
    }

    // 🧾 Read POST body
    private static String readRequestBody(HttpExchange exchange) throws IOException {
        InputStream is = exchange.getRequestBody();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int read;
        while ((read = is.read(buffer)) != -1) {
            baos.write(buffer, 0, read);
        }
        return baos.toString();
    }
}
