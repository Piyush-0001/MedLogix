const DELIVERY_API = "/api/deliveries";
const REPORT_API = "/api/reports/vendors";

const form = document.getElementById("deliveryForm");
const submitButton = document.getElementById("submitButton");

// Format monetary values in Indian rupees
function money(amount) {
    return Number(amount ?? 0).toLocaleString("en-IN", {
        style: "currency",
        currency: "INR"
    });
}

// Format timestamps
function formatDate(value) {
    if (!value) return "-";

    return new Date(value).toLocaleString("en-IN");
}

// Display success or error message
function showMessage(message, type) {
    const element = document.getElementById("message");

    element.textContent = message;
    element.className = type;
}

// Handle API responses
async function apiRequest(url, options = {}) {

    const response = await fetch(url, options);

    const data = await response.json().catch(() => null);

    if (!response.ok) {

        let message = `Request failed: ${response.status}`;

        if (data?.message) {
            message = data.message;
        } else if (data?.detail) {
            message = data.detail;
        } else if (data && typeof data === "object") {
            message = Object.values(data).join(" | ");
        }

        throw new Error(message);
    }

    return data;
}

// Submit delivery details
form.addEventListener("submit", async function (event) {

    event.preventDefault();

    const delivery = Object.fromEntries(new FormData(form));

    delivery.originalPayout = Number(delivery.originalPayout);

    submitButton.disabled = true;
    submitButton.textContent = "Processing...";

    try {

        const result = await apiRequest(DELIVERY_API, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(delivery)
        });

        showMessage(
            `Delivery ${result.deliveryId} recorded successfully. ` +
            `Status: ${result.status} | ` +
            `Penalty: ${money(result.penaltyAmount)} | ` +
            `Net Payout: ${money(result.netPayout)}`,
            "success"
        );

        // Retain vendor details for easier consecutive entries
        form.elements.deliveryId.value = "";

        await loadDashboard();

    } catch (error) {

        showMessage(error.message, "danger");

    } finally {

        submitButton.disabled = false;
        submitButton.textContent =
            "Record Delivery & Calculate Penalty";
    }
});

// Create table cells safely
function addCell(row, value, className = "") {

    const cell = document.createElement("td");

    cell.textContent = value ?? "-";

    if (className) {
        cell.className = className;
    }

    row.appendChild(cell);

    return cell;
}

// Display empty table message
function showEmptyTable(table, columns) {

    const row = table.insertRow();
    const cell = row.insertCell();

    cell.colSpan = columns;
    cell.textContent = "No records available.";
    cell.style.textAlign = "center";
}

// Render delivery history
function renderDeliveries(deliveries) {

    const table = document.getElementById("deliveryTable");

    table.replaceChildren();

    if (deliveries.length === 0) {
        showEmptyTable(table, 11);
        return;
    }

    deliveries.sort((a, b) =>
        String(b.calculatedAt).localeCompare(String(a.calculatedAt))
    );

    deliveries.forEach(delivery => {

        const row = table.insertRow();

        addCell(row, delivery.deliveryId);
        addCell(row, delivery.vendorName);
        addCell(row, delivery.contractReference);
        addCell(row, delivery.hospitalName);
        addCell(row, formatDate(delivery.promisedAt));
        addCell(row, formatDate(delivery.actualAt));

        const statusCell = row.insertCell();
        const badge = document.createElement("span");

        badge.textContent = delivery.status;

        badge.className = delivery.status === "DELAYED"
            ? "status delayed"
            : "status on-time";

        statusCell.appendChild(badge);

        addCell(row, money(delivery.originalPayout));
        addCell(row, money(delivery.penaltyAmount), "danger");
        addCell(row, money(delivery.netPayout), "success");
        addCell(row, formatDate(delivery.calculatedAt));

    });
}

// Render vendor payout summary
function renderVendorSummary(vendors) {

    const table = document.getElementById("vendorTable");

    table.replaceChildren();

    if (vendors.length === 0) {
        showEmptyTable(table, 7);
        return;
    }

    vendors.forEach(vendor => {

        const row = table.insertRow();

        addCell(row, vendor.vendorId);
        addCell(row, vendor.vendorName);
        addCell(row, vendor.totalDeliveries);
        addCell(row, vendor.delayedDeliveries);
        addCell(row, money(vendor.totalOriginalPayout));
        addCell(row, money(vendor.totalPenalty), "danger");
        addCell(row, money(vendor.totalNetPayout), "success");

    });
}

// Update dashboard statistics
function renderStatistics(vendors) {

    let totalDeliveries = 0;
    let delayedDeliveries = 0;
    let grossPayout = 0;
    let totalPenalty = 0;
    let netPayout = 0;

    vendors.forEach(vendor => {

        totalDeliveries += Number(vendor.totalDeliveries);
        delayedDeliveries += Number(vendor.delayedDeliveries);
        grossPayout += Number(vendor.totalOriginalPayout);
        totalPenalty += Number(vendor.totalPenalty);
        netPayout += Number(vendor.totalNetPayout);

    });

    document.getElementById("totalDeliveries")
        .textContent = totalDeliveries;

    document.getElementById("delayedDeliveries")
        .textContent = delayedDeliveries;

    document.getElementById("grossPayout")
        .textContent = money(grossPayout);

    document.getElementById("totalPenalty")
        .textContent = money(totalPenalty);

    document.getElementById("netPayout")
        .textContent = money(netPayout);
}

// Fetch both reports and refresh dashboard
async function loadDashboard() {

    try {

        const [deliveries, vendors] = await Promise.all([
            apiRequest(DELIVERY_API),
            apiRequest(REPORT_API)
        ]);

        renderDeliveries(deliveries);
        renderVendorSummary(vendors);
        renderStatistics(vendors);

    } catch (error) {

        showMessage(
            "Unable to load dashboard: " + error.message,
            "danger"
        );
    }
}

// Load dashboard when the page opens
loadDashboard();