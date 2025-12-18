document.addEventListener("DOMContentLoaded", () => {

    const messages = [
        "Duplicate promo code in request",
        "500 Internal Server Error on POST for CustId API",
        "Transaction info insertion failed because of token already used",
        "Exception while checking lookUpAcctInfoUpgrade",
        "Getting Exception while Fetching AcctInfo",
        "Exception While Making iovationCallUpgrade"
    ];

    const tableBody = document.getElementById("error-table-body");

    if (!tableBody) {
        console.error("Table body not found!");
        return;
    }

    messages.forEach(message => {
        const row = document.createElement("tr");

        const messageCell = document.createElement("td");
        messageCell.textContent = message;

        const actionCell = document.createElement("td");
        const btn = document.createElement("button");
        btn.textContent = "Suggestion";
        btn.onclick = () => getSuggestion(message);

        actionCell.appendChild(btn);

        row.appendChild(messageCell);
        row.appendChild(actionCell);

        tableBody.appendChild(row);
    });
});

async function getSuggestion(message) {
    openModal("<p>Thinking...</p>");

    try {
        const response = await fetch("http://localhost:8081/ask", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ question: message })
        });

        const data = await response.json();
        openModal(data.answer);

    } catch (e) {
        openModal("<p style='color:red'>Failed to fetch suggestion</p>");
    }
}

function openModal(html) {
    document.getElementById("modal-body").innerHTML = html;
    document.getElementById("modal").classList.remove("hidden");
}

function closeModal() {
    document.getElementById("modal").classList.add("hidden");
}
