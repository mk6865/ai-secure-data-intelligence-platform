const analyzeTextBtn = document.getElementById("analyzeTextBtn");
const uploadFileBtn = document.getElementById("uploadFileBtn");
const resultWrapper = document.getElementById("resultWrapper");

analyzeTextBtn.addEventListener("click", async function () {
    const inputType = document.getElementById("inputType").value;
    const content = document.getElementById("textContent").value;
    const mask = document.getElementById("textMask").checked;
    const blockHighRisk = document.getElementById("textBlockHighRisk").checked;
    const logAnalysis = document.getElementById("textLogAnalysis").checked;

    if (!content.trim()) {
        resultWrapper.innerHTML = "<p>Please enter text content first.</p>";
        return;
    }

    const requestData = {
        inputType: inputType,
        content: content,
        options: {
            mask: mask,
            blockHighRisk: blockHighRisk,
            logAnalysis: logAnalysis
        }
    };

    try {
        resultWrapper.innerHTML = "<p>Analyzing text...</p>";

        const response = await fetch("/api/analyze/text", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(requestData)
        });

        const data = await response.json();
        renderResult(data);
    } catch (error) {
        resultWrapper.innerHTML = "<p>Error while analyzing text.</p>";
        console.error(error);
    }
});

uploadFileBtn.addEventListener("click", async function () {
    const fileInput = document.getElementById("fileInput");
    const file = fileInput.files[0];
    const mask = document.getElementById("fileMask").checked;
    const blockHighRisk = document.getElementById("fileBlockHighRisk").checked;
    const logAnalysis = document.getElementById("fileLogAnalysis").checked;

    if (!file) {
        resultWrapper.innerHTML = "<p>Please select a file first.</p>";
        return;
    }

    const formData = new FormData();
    formData.append("file", file);
    formData.append("mask", mask);
    formData.append("blockHighRisk", blockHighRisk);
    formData.append("logAnalysis", logAnalysis);

    try {
        resultWrapper.innerHTML = "<p>Uploading and analyzing file...</p>";

        const response = await fetch("/api/analyze/file", {
            method: "POST",
            body: formData
        });

        const data = await response.json();
        renderResult(data);
    } catch (error) {
        resultWrapper.innerHTML = "<p>Error while uploading file.</p>";
        console.error(error);
    }
});

function renderResult(data) {
    let findingsHtml = "";

    if (data.findings && data.findings.length > 0) {
        data.findings.forEach(function (finding) {
            findingsHtml += `
                <div class="result-item">
                    <div><strong>Type:</strong> ${finding.type || "-"}</div>
                    <div><strong>Value:</strong> ${finding.value || "-"}</div>
                    <div><strong>Risk:</strong> ${finding.risk || "-"}</div>
                    <div><strong>Line:</strong> ${finding.lineNumber || "-"}</div>
                    <div><strong>Description:</strong> ${finding.description || "-"}</div>
                </div>
            `;
        });
    } else {
        findingsHtml = "<p>No findings detected.</p>";
    }

    let insightsHtml = "";
    if (data.insights && data.insights.length > 0) {
        data.insights.forEach(function (insight) {
            insightsHtml += `<li>${insight}</li>`;
        });
        insightsHtml = `<ul>${insightsHtml}</ul>`;
    } else {
        insightsHtml = "<p>No insights available.</p>";
    }

    resultWrapper.innerHTML = `
        <div class="result-item">
            <div class="result-title">Summary</div>
            <div>${data.summary || "-"}</div>
        </div>

        <div class="result-item">
            <div><strong>Content Type:</strong> ${data.contentType || "-"}</div>
            <div><strong>Risk Score:</strong> ${data.riskScore || "-"}</div>
            <div><strong>Risk Level:</strong> ${data.riskLevel || "-"}</div>
            <div><strong>Action:</strong> ${data.action || "-"}</div>
        </div>

        <div class="result-item">
            <div class="result-title">Findings</div>
            ${findingsHtml}
        </div>

        <div class="result-item">
            <div class="result-title">Insights</div>
            ${insightsHtml}
        </div>

        <div class="result-item">
            <div class="result-title">Masked Content</div>
            <div class="pre-box">${data.maskedContent || "-"}</div>
        </div>
    `;
}