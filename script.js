let keyPair;

const backendUrl = "http://localhost:8080"; // ✅ Use this everywhere for backend calls

document.getElementById('generateWallet').addEventListener('click', async () => {
    try {
        const response = await fetch(`${backendUrl}/generate-wallet`);
        if (!response.ok) throw new Error('Backend error');

        const data = await response.json();
        document.getElementById('publicKey').value = data.publicKey;
        document.getElementById('privateKey').value = data.privateKey;

        keyPair = { publicKey: data.publicKey, privateKey: data.privateKey };
    } catch (error) {
        console.error("Wallet Error:", error);
        alert("❌ Unable to connect to backend.");
    }
});

document.getElementById('signTransactionBtn').addEventListener('click', async () => {
    if (!keyPair) {
        alert("Generate a wallet first!");
        return;
    }

    const to = document.getElementById('toAddress').value;
    const amount = document.getElementById('amount').value;

    if (!to || !amount || isNaN(amount)) {
        alert("Enter valid recipient and amount.");
        return;
    }

    // Create a plain string to sign (you could hash this too)
    const plainData = `${keyPair.publicKey}:${to}:${parseFloat(amount)}`;

    try {
        const response = await fetch(`${backendUrl}/sign-transaction`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                data: plainData,
                privateKey: keyPair.privateKey
            })
        });

        if (!response.ok) throw new Error("Transaction signing failed");

        const signedTx = await response.json();

        document.getElementById('signedTransactionDisplay').innerHTML = `
            <div class="block">
                <h3>✅ Signed Transaction</h3>
                <p><strong>From:</strong> ${keyPair.publicKey}</p>
                <p><strong>To:</strong> ${to}</p>
                <p><strong>Amount:</strong> ${parseFloat(amount)}</p>
                <p><strong>Signature:</strong> <button class="copy-btn" onclick="copyToClipboard('${signedTx.signature}')">Copy</button><br><code>${signedTx.signature}</code></p>
                <p><strong>Hash:</strong> <button class="copy-btn" onclick="copyToClipboard('${signedTx.hash}')">Copy</button><br><code>${signedTx.hash}</code></p>
                <button class="neon-button" onclick='downloadJSON(${JSON.stringify(JSON.stringify(signedTx))})'>⬇️ Download JSON</button>
            </div>
        `;
    } catch (error) {
        console.error("Transaction Error:", error);
        alert("❌ Failed to sign transaction.");
    }
});


// ----------------- Existing Code (unchanged parts) -----------------

document.getElementById('fileInput').addEventListener('change', function (e) {
    const file = e.target.files[0];
    if (!file) return;
    const reader = new FileReader();
    reader.onload = function (event) {
        try {
            const blockchain = JSON.parse(event.target.result);
            window.originalBlockchain = blockchain;
            displayBlockchain(blockchain);
        } catch (err) {
            alert("Invalid JSON file!");
        }
    };
    reader.readAsText(file);
});

document.getElementById('searchInput').addEventListener('input', function (e) {
    const query = e.target.value.toLowerCase();
    const filtered = window.originalBlockchain?.filter((block, index) =>
        index.toString().includes(query) || block.hash?.toLowerCase().includes(query)
    );
    displayBlockchain(filtered || []);
});

function displayBlockchain(blocks) {
    const container = document.getElementById('blockchainContainer');
    container.innerHTML = '';
    blocks.forEach((block, index) => {
        const blockDiv = document.createElement('div');
        blockDiv.className = 'block';
        blockDiv.innerHTML = `
            <h3>Block #${index}</h3>
            <p><strong>Hash:</strong> ${block.hash}</p>
            <p><strong>Previous Hash:</strong> ${block.previousHash}</p>
            <p><strong>Nonce:</strong> ${block.nonce}</p>
        `;
        blockDiv.addEventListener('click', () => showModal(block, index));
        container.appendChild(blockDiv);
    });
}

function showModal(block, index) {
    document.getElementById('blockDetails').innerHTML = `
        <h2>Block #${index}</h2>
        <p><strong>Timestamp:</strong> ${block.timestamp || 'N/A'}</p>
        <p><strong>Hash:</strong> ${block.hash}</p>
        <p><strong>Previous Hash:</strong> ${block.previousHash}</p>
        <p><strong>Nonce:</strong> ${block.nonce}</p>
        <p><strong>Data:</strong><br><pre>${JSON.stringify(block.data, null, 2)}</pre></p>
    `;
    document.getElementById('blockModal').style.display = 'block';
}

document.getElementById('closeModal').addEventListener('click', () => {
    document.getElementById('blockModal').style.display = 'none';
});

function copyToClipboard(text) {
    navigator.clipboard.writeText(text).then(() => alert("Copied!"));
}

function downloadJSON(jsonString) {
    const blob = new Blob([JSON.parse(jsonString)], { type: 'application/json' });
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'signed_transaction.json';
    a.click();
    URL.revokeObjectURL(url);
}

document.getElementById('themeToggle').addEventListener('change', function () {
    document.body.classList.toggle('light');
    document.querySelectorAll('.tx-input').forEach(el => el.classList.toggle('light'));
});
