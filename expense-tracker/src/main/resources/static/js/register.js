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


const registerForm =
    document.getElementById("registerForm");


registerForm.addEventListener(
    "submit",
    function(event) {

        const password =
            document.getElementById("password").value;

        const confirmPassword =
            document.getElementById("confirmPassword").value;

        const message =
            document.getElementById("registerMessage");


        /* Check password */

        if (password !== confirmPassword) {


            message.textContent =
                "Passwords do not match.";

            message.style.color =
                "#ff7777";

            return;
        }


        /*
            Passwords match.

            Do NOT use event.preventDefault()
            here.

            The form will now be sent to
            Spring Boot → /register
        */
    }
);