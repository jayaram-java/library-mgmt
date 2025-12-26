$(document).ready(function() {
	const libraryUrl = "bookDetails";

	const togglePassword = document.querySelector('#togglePassword');
	const password = document.querySelector('#password');

	togglePassword.addEventListener('click', function() {
		const type = password.getAttribute('type') === 'password' ? 'text' : 'password';
		password.setAttribute('type', type);
		this.classList.toggle('fa-eye-slash');
	});

	$("#login").click(function() {
		let username = $("#username").val();
		let password = $("#password").val();

		console.log("Username: ", username);
		console.log("Password: ", password);

		if (username && password) {
			let loginRequest = {
				"username": username,
				"password": password,
			};

			console.log("Sending loginDto: ", loginRequest);

			$.ajax({
				url: "/library-mgmt/api/auth/signin",
				type: "POST",
				dataType: 'json',
				contentType: "application/json",
				data: JSON.stringify(loginRequest),
				success: function(response) {
					console.log("Server Response: ", response);

					if (response && response.accessToken) {
						//  Store token
						localStorage.setItem("accessToken", response.accessToken);
						localStorage.setItem("username", response.username);
						localStorage.setItem("roles", JSON.stringify(response.roles));

						swal({
							title: "",
							text: "Logged in Successfully.",
							type: "success",
							confirmButtonColor: '#DD6B55',
							confirmButtonText: 'Ok',
						}, function(isConfirm) {
							if (isConfirm) {
								window.location.href = libraryUrl;
							}
						});

					} else {
						swal({
							title: "",
							text: "Username or password is incorrect",
							type: "warning",
						});
					}
				},
				error: function(xhr, status, error) {
					console.log("AJAX Error: ", xhr, status, error);
					swal({
						title: "",
						text: "An error occurred: " + error,
						type: "error",
					});
				}
			});
		} else {
			swal({
				title: "",
				text: "Please enter all fields",
				type: "warning",
			});
		}
	});

	$("#password").keyup(function(event) {
		if (event.keyCode === 13) {
			$("#login").click();
		}
	});

});
