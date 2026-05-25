<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Real Nest Login</title>
<link
	href="https://fonts.googleapis.com/css2?family=Jost:wght@400;600&display=swap"
	rel="stylesheet" />
<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: "Jost", sans-serif;
}

body {
	background-color: #f4f4f4;
	height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
}

.container {
	display: flex;
	width: 90%;
	max-width: 1000px;
	height: 90vh;
	background-color: #fff;
	border-radius: 25px;
	overflow: hidden;
	box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
}

.left-section {
	flex: 1;
	background: url("upload/rowhouses.jpg") no-repeat center/cover;
	position: relative;
	display: flex;
	justify-content: center;
	align-items: flex-end;
	padding: 20px;
	color: white;
}

.left-section .text {
	background-color: transparent;
	padding: 20px;
	border-radius: 10px;
	width: 100%;
}

.left-section h3 {
	font-size: 18px;
	margin-bottom: 10px;
}

.left-section p {
	font-size: 14px;
}

.right-section {
	flex: 1;
	padding: 40px;
	display: flex;
	flex-direction: column;
	justify-content: center;
	position: relative;
}

.right-section button.top-login {
	position: absolute;
	top: 20px;
	right: 20px;
	background-color: #2c2c2c;
	color: white;
	border: none;
	padding: 6px 16px;
	border-radius: 20px;
	cursor: pointer;
}

.right-section h2 {
	font-weight: 600;
	margin-bottom: 10px;
}

.right-section p {
	font-size: 14px;
	margin-bottom: 30px;
}

.form-group {
	margin-bottom: 20px;
}

input[type="number"], input[type="password"] {
	width: 100%;
	padding: 10px 15px;
	border: 1px solid #ccc;
	border-radius: 20px;
	font-size: 16px;
}

.form-options {
	display: flex;
	justify-content: flex-end;
	align-items: center;
	font-size: 14px;
	margin-bottom: 20px;
}

.login-btn {
	background-color: #00aaff;
	color: white;
	padding: 12px;
	border: none;
	border-radius: 25px;
	font-size: 16px;
	cursor: pointer;
	margin-bottom: 15px;
}

.login-btn:hover, #sendOtpBtn:hover {
	background-color: #43c0ff;
}

.divider {
	text-align: center;
	font-size: 14px;
	margin: 10px 0;
}

.register-link {
	text-align: center;
	font-size: 14px;
	color: #888;
}

.register-link a {
	color: #00aaff;
	text-decoration: none;
}

#sendOtpBtn {
	padding: 10px 16px;
	border-radius: 20px;
	background-color: #00aaff;
	color: white;
	border: none;
	cursor: pointer;
}

#loader {
	display: none;
	text-align: center;
	color: #666;
	font-size: 14px;
	margin-bottom: 10px;
}

@media ( max-width : 768px) {
	.container {
		flex-direction: column;
		height: auto;
	}
	.left-section {
		height: 250px;
		justify-content: flex-end;
	}
	.right-section {
		padding: 30px 20px;
	}
	.form-group input[type="password"], .form-group input[type="text"] {
		padding-right: 35px;
	}
}
</style>
</head>
<body>
	<div class="container">
		<div class="left-section">
			<div class="text">
				<h3>Manage Properties Efficiently</h3>
				<p>Easily track rent payments, maintenance requests, and tenant
					communications in one place. Say goodbye to the hassle of manual
					management.</p>
			</div>
		</div>

		<div class="right-section">
			<h2>Welcome Back to Real Nest!</h2>
			<p>Sign in your account</p>

			<!-- Mobile Input + Send OTP Button -->
			<div class="form-group"
				style="display: flex; gap: 10px; align-items: center;">
				<input type="number" id="mobileInput"
					placeholder="Enter Your Registered Mobile No." maxlength="10"
					style="flex: 1;" />
				<button type="button" id="sendOtpBtn">Send OTP</button>
			</div>

			<!-- Loader -->
			<div id="loader">Processing...</div>

			<div class="form-group" style="position: relative; width: 100%;">
				<input type="number" id="otpInput" placeholder="OTP" maxlength="4"
					style="padding-right: 35px; width: 100%;" /> <span
					id="toggleOtpVisibility"
					style="position: absolute; right: 10px; top: 50%; transform: translateY(-50%); cursor: pointer; font-size: 16px; color: #555;">
				</span>
			</div>



			<!-- Resend Link -->
			<!-- <div class="form-options">
				<a id="resendOtpLink">Resend OTP</a>
			</div>  -->

			<!-- Login Button -->
			<button class="login-btn" id="loginBtn">Login</button>
			<!-- Loader -->
			<div id="loader" style="display: none;">Loading...</div>
			<div class="divider">or</div>
			<div class="register-link">
				Don't have an account? <a href="registration">Register</a>
			</div>
		</div>
	</div>

	<!-- JS Script -->
	<script src="js/login.js"></script>
</body>
</html>
