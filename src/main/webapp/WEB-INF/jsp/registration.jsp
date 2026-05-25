<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Real Nest - Create Account</title>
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

.left-section::before {
    content: "";
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: linear-gradient(to bottom, rgba(0,0,0,0.1), rgba(0,0,0,0.7));
}

.left-section .text {
	position: relative;
	background-color: transparent;
	padding: 20px;
	border-radius: 10px;
	width: 100%;
    z-index: 1;
}

.left-section h3 {
	font-size: 24px;
	margin-bottom: 10px;
    font-weight: 600;
}

.left-section p {
	font-size: 16px;
    opacity: 0.9;
}

.right-section {
	flex: 1;
	padding: 40px;
	display: flex;
	flex-direction: column;
	justify-content: center;
	position: relative;
    overflow-y: auto;
}

.right-section h2 {
	font-weight: 600;
	margin-bottom: 5px;
    color: #2c2c2c;
}

.right-section p.subtitle {
	font-size: 14px;
	margin-bottom: 25px;
    color: #666;
}

.form-group {
	margin-bottom: 15px;
}

.form-group label {
    display: block;
    font-size: 14px;
    margin-bottom: 5px;
    font-weight: 500;
    color: #444;
}

input {
	width: 100%;
	padding: 12px 15px;
	border: 1px solid #ddd;
	border-radius: 15px;
	font-size: 15px;
    transition: all 0.3s ease;
}

input:focus {
    outline: none;
    border-color: #00aaff;
    box-shadow: 0 0 0 3px rgba(0, 170, 255, 0.1);
}

.register-btn {
	background-color: #00aaff;
	color: white;
	padding: 14px;
	border: none;
	border-radius: 25px;
	font-size: 16px;
	cursor: pointer;
	margin-top: 10px;
	margin-bottom: 15px;
    font-weight: 600;
    transition: background-color 0.3s ease;
}

.register-btn:hover {
	background-color: #0088cc;
}

.login-link {
	text-align: center;
	font-size: 14px;
	color: #888;
}

.login-link a {
	color: #00aaff;
	text-decoration: none;
    font-weight: 600;
}

#loader {
	display: none;
	text-align: center;
	color: #666;
	font-size: 14px;
	margin-bottom: 10px;
}

#message {
    text-align: center;
    font-size: 14px;
    margin-bottom: 10px;
    padding: 10px;
    border-radius: 10px;
    display: none;
}

.success {
    background-color: #d4edda;
    color: #155724;
}

.error {
    background-color: #f8d7da;
    color: #721c24;
}

@media ( max-width : 768px) {
	.container {
		flex-direction: column;
		height: auto;
	}
	.left-section {
		height: 200px;
	}
	.right-section {
		padding: 30px 20px;
	}
}
</style>
</head>
<body>
	<div class="container">
		<div class="left-section">
			<div class="text">
				<h3>Join Real Nest</h3>
				<p>Start managing your property portfolio with the most advanced tools in the market.</p>
			</div>
		</div>

		<div class="right-section">
			<h2>Create Account</h2>
			<p class="subtitle">Join us and simplify your property management</p>

            <div id="message"></div>

            <form id="registrationForm">
                <div class="form-group">
                    <label>Full Name</label>
                    <input type="text" id="name" placeholder="Enter your full name" required />
                </div>

                <div class="form-group">
                    <label>Email Address</label>
                    <input type="email" id="email" placeholder="email@example.com" required />
                </div>

                <div class="form-group">
                    <label>Mobile Number</label>
                    <input type="tel" id="mobile" placeholder="10-digit mobile number" maxlength="10" required />
                </div>

                <div class="form-group">
                    <label>Password</label>
                    <input type="password" id="password" placeholder="Create a strong password" required />
                </div>

                <div class="form-group">
                    <label>Admin ID (Optional)</label>
                    <input type="text" id="adminId" placeholder="Custom Admin ID" />
                </div>

                <button type="submit" class="register-btn" id="registerBtn">Create Account</button>
            </form>

			<div id="loader">Creating account...</div>
			
			<div class="login-link">
				Already have an account? <a href="./">Login</a>
			</div>
		</div>
	</div>

	<!-- JS Script -->
	<script src="js/registration.js"></script>
</body>
</html>
