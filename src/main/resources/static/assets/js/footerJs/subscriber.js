document.getElementById("subscribeForm").addEventListener("submit", function(e) {
    e.preventDefault();

    let form = this;
    let formData = new FormData(form);

    document.querySelector(".loading").style.display = "block";
    document.querySelector(".error-message").style.display = "none";
    document.querySelector(".sent-message").style.display = "none";

    fetch("/subscribe", {
        method: "POST",
        body: formData
    })
        .then(response => response.text())   // 👉 yaha fix
        .then(data => {

            document.querySelector(".loading").style.display = "none";

            let preloader = document.getElementById("preloader");
            if (preloader) preloader.style.display = "none";

            if (data === "CREATED") {
                document.querySelector(".sent-message").innerText = "Subscribed successfully!";
                document.querySelector(".sent-message").style.display = "block";
            }
            else if (data === "UPDATED") {
                document.querySelector(".sent-message").innerText = "Re-activated successfully!";
                document.querySelector(".sent-message").style.display = "block";
            }
            else if (data === "ALREADY") {
                document.querySelector(".error-message").innerText = "Already subscribed!";
                document.querySelector(".error-message").style.display = "block";
            }

            form.reset();
        })
        .catch(error => {
            document.querySelector(".loading").style.display = "none";
            document.querySelector(".error-message").innerText = "Something went wrong!";
            document.querySelector(".error-message").style.display = "block";
        });
});