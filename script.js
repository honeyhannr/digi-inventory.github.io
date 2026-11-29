function login() {
    let user = document.getElementById("username").value;
    let pass = document.getElementById("password").value;

    if (user === "admin" && pass === "password123") {
        document.getElementById("login").classList.add("hidden");
        document.getElementById("dashboard").classList.remove("hidden");
    } else {
        document.getElementById("message").innerText =
            "Incorrect username or password!";
    }
}

function logout() {
    document.getElementById("dashboard").classList.add("hidden");
    document.getElementById("login").classList.remove("hidden");
}

function showPage(page) {
    document.getElementById("content").innerHTML =
        "<h2>" + page + "</h2><p>Welcome to " + page + " Management.</p>";
}