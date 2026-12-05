
function showPassword(inputId, button) {
    const input = document.getElementById(inputId);

    if (input.type === "password") {
        input.type = "text";
        button.textContent = "🙈";
    } else {
        input.type = "password";
        button.textContent = "👁";
    }
}

const loginForm = document.getElementById("loginForm");
const loginButton = document.getElementById("loginButton");

loginButton.addEventListener("click", function () {
    loginForm.requestSubmit();
});

loginForm.addEventListener("submit", async function (event) {
    event.preventDefault();

    const email = document.getElementById("loginUsername").value;
    const password = document.getElementById("loginPassword").value;

    try {
        const response = await fetch("http://localhost:8081/api/users/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email: email,
                password: password
            })
        });

        if (!response.ok) {
            alert("Invalid email or password!");
            return;
        }

        const user = await response.json();

        localStorage.setItem("expenseUser", JSON.stringify(user));
        localStorage.setItem("isLoggedIn", "true");

        const vaultIcon = document.getElementById("vaultIcon");
        const vaultRing = document.querySelector(".vault-ring");

        if (vaultIcon) {
            vaultIcon.classList.add("unlocked");
        }

        if (vaultRing) {
            vaultRing.textContent = "🔓";
        }

        loginButton.textContent = "🔓 Vault Unlocked!";

        setTimeout(function () {
            window.location.href = "/dashboard";
        }, 700);

    } catch (error) {
        alert("Cannot connect to the server. Please start the backend.");
        console.error(error);
    }
});
