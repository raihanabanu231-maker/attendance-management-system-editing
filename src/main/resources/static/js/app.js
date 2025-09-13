function goLogin() {
    window.location.href = "login.html";
}

function login() {
    let role = document.getElementById("role").value;

    if (role === "admin") {
        window.location.href = "admin-approval.html";
    } else {
        window.location.href = "employee-dashboard.html";
    }
}

function checkIn() {
    document.getElementById("status").innerText =
        "Checked In Successfully at " + new Date().toLocaleTimeString();
}

function checkOut() {
    document.getElementById("status").innerText =
        "Checked Out Successfully at " + new Date().toLocaleTimeString();
}
