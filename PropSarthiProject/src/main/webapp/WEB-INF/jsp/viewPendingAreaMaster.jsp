<!-- <%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%> -->
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<script src="https://kit.fontawesome.com/ae73087723.js"
	crossorigin="anonymous"></script>
<link href="https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css"
	rel="stylesheet" />
<script
	src="https://cdnjs.cloudflare.com/ajax/libs/apexcharts/3.46.0/apexcharts.min.js"></script>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css"
	integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm"
	crossorigin="anonymous" />
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" />
<script src="https://code.jquery.com/jquery-3.2.1.slim.min.js"
	integrity="sha384-KJ3o2DKtIkvYIK3UENzmM7KCkRr/rE9/Qpg6aAZGJwFDMVNA/GpGFF93hXpG5KkN"
	crossorigin="anonymous"></script>
<script
	src="https://cdn.jsdelivr.net/npm/popper.js@1.12.9/dist/umd/popper.min.js"
	integrity="sha384-ApNbgh9B+Y1QKtv3Rn7W3mgPxhU9K/ScQsAP7hUibX39j7fakFPskvXusvfa0b4Q"
	crossorigin="anonymous"></script>
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/js/bootstrap.min.js"
	integrity="sha384-JZR6Spejh4U02d8jOt6vLEHfe/JQGiRRSQQxSfFWpi1MquVdAyjUar5+76PVCmYl"
	crossorigin="anonymous"></script>
<title>Properties</title>
<link rel="stylesheet" href="property2.css" />
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link href="https://fonts.googleapis.com/css2?family=Jost&display=swap"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" />

<style>
@import
	url("https://fonts.googleapis.com/css2?family=Inter:ital,opsz,wght@0,14..32,100..900;1,14..32,100..900&display=swap")
	;

:root {
	scroll-behavior: smooth;
	--primary: #4154f1;
	--secondary: #717ff5;
	--bgColor: #f4f1f8b3;
}

* {
	margin: 0px;
	padding: 0;
	font-family: jost;
	box-sizing: border-box;
}

body {
	font-family: jost;
	color: #444444;
	background: var(--bgColor);
	margin: 8px;
}

a {
	text-decoration: none;
	cursor: pointer;
	color: var(--primary);
}

a:hover {
	color: var(--secondary);
	text-decoration: none;
}

h1, h2, h3, h4, h5, h6 {
	font-family: "Nunito", sans-serif;
}

.dropdown-menu {
	border-radius: 4px;
	padding: 10px 0;
	-webkit-animation-name: dropdown-animate;
	animation: dropdown-animate;
	-webkit-animation-duration: 0.2s;
	animation-duration: 0.2s;
	-webkit-animation-fill-mode: both;
	animation-fill-mode: both;
	border: 0;
	box-shadow: 0 5px 30px 0 rgba(82, 63, 105, 0.2);
}

.dropdown-menu .dropdown-header, .dropdown-menu .dropdown-footer {
	text-align: center;
	font-size: 15px;
	padding: 10px 25px;
}

.dropdown-menu .dropdown-footer a {
	color: #444444;
	text-decoration: underline;
}

.dropdown-menu .dropdown-footer a:hover {
	text-decoration: none;
}

.dropdown-menu .dropdown-divider {
	color: #a5c5fe;
	margin: 0;
}

.dropdown-menu .dropdown-item {
	font-size: 14px;
	padding: 10px 15px;
	transition: 0.3s;
}

.dropdown-menu .dropdown-item i {
	margin-right: 10px;
	font-size: 18px;
	line-height: 0;
}

.dropdown-menu .dropdown-item:hover {
	background-color: #f6f9ff;
}

.dropdown-toggle::after {
	display: inline-block;
	border-right: 0;
	border-left: 0;
	border-bottom: 0;
}

@media ( min-width : 768px) {
	.dropdown-menu-arrow::before {
		content: "";
		width: 13px;
		height: 13px;
		background: #fff;
		position: absolute;
		top: -7px;
		right: 20px;
		transform: rotate(45deg);
		border-top: 1px solid #eaedf1;
		border-left: 1px solid #eaedf1;
	}
}

@
-webkit-keyframes dropdown-animate { 0% {
	opacity: 0;
}

100
%
{
opacity
:
1;
}
0
%
{
opacity
:
0;
}
}
@
keyframes dropdown-animate { 0% {
	opacity: 0;
}

100
%
{
opacity
:
1;
}
0
%
{
opacity
:
0;
}
}

/* Card */
.card {
	margin-bottom: 30px;
	border: none;
	border-radius: 5px;
	box-shadow: 0px 0 30px rgba(1, 41, 112, 0.1);
	cursor: pointer;
}

.card-header, .card-footer {
	border-color: #ebeef4;
	background-color: #fff;
	color: #798eb3;
	padding: 15px;
}

.card-title {
	padding: 14px 0 0 0;
	font-size: 18px;
	font-weight: 600;
	color: #012970;
	letter-spacing: 1px;
	margin: 0;
	/* font-family: 'Roboto', sans-serif; */
}

.card-title span {
	color: #899bbd;
	font-size: 14px;
	font-weight: 400;
}

.card-body {
	padding: 0px 20px 10px 20px;
}

.card-img-overlay {
	background-color: rgba(255, 255, 255, 0.6);
}

/* Logo section */
.header {
	transition: all 0.5s;
	z-index: 997;
	height: 70px;
	/* box-shadow: 0 2px 10px rgba(1, 41, 112, 0.1); */
	background: #fff;
	padding-left: 20px;
	/* margin: 10px; */
	box-shadow: 0px 0 30px rgba(1, 41, 112, 0.1);
	border-radius: 13px;
	justify-content: space-between;
}

.header .toggle-sidebar-btn {
	font-size: 25px;
	padding-left: 10px;
	cursor: pointer;
	color: #8c57ff;
	margin: 0px 10px;
}

.logo {
	line-height: 1;
}

@media ( min-width : 1200px) {
	.logo {
		width: 280px;
		position: relative;
		top: -2px;
	}
}

.logo img {
	max-height: 60px;
	margin-right: 6px;
}

.header-right div {
	gap: 40px;
}

@media ( max-width : 600px) {
	.header-right div {
		gap: 20px;
	}
	.header-right h4 {
		font-size: 16px;
	}
	.profile-head {
		gap: 1px;
	}
	.header-right p {
		font-size: 12px;
	}
}

.sidebar {
	position: fixed;
	top: 70px;
	left: 0;
	bottom: 0;
	width: 250px;
	z-index: 996;
	transition: all 0.3s;
	/* padding: 20px; */
	overflow-y: auto;
	scrollbar-width: thin;
	scrollbar-color: #e3ecfc;
	/* box-shadow: 0px 0px 20px rgba(1, 41, 112, 0.1); */
	background: white;
	/* background: linear-gradient(90deg, rgba(87, 199, 133, 1) 0%, rgba(14, 171, 79, 1) 50%); */
	font-family: jost;
	border-radius: 6px;
	margin: 19px;
	margin-left: 12px;
	box-shadow: 0px 0 30px rgba(1, 41, 112, 0.1);
}

@media ( max-width : 1199px) {
	.sidebar {
		left: -250px;
	}
}

.sidebar::-webkit-scrollbar {
	width: 4px;
	height: 8px;
	background-color: #fff;
}

.sidebar::-webkit-scrollbar-thumb {
	background-color: #ffffff;
}

@media ( min-width : 1200px) {
	#main, #footer {
		margin-left: 250px;
	}
}

@media ( max-width : 1199px) {
	.toggle-sidebar .sidebar {
		left: 0;
	}
}

@media ( min-width : 1200px) {
	.toggle-sidebar #main, .toggle-sidebar #footer {
		margin-left: 0;
	}
	.toggle-sidebar .sidebar {
		left: -250px;
	}
}

.sidebar-nav {
	padding: 0;
	margin: 0;
	list-style: none;
}

.sidebar-nav li {
	padding: 0;
	margin: 0;
	list-style: none;
}

.sidebar-nav .nav-item {
	margin-bottom: 5px;
}

.sidebar-nav .nav-heading {
	font-size: 11px;
	text-transform: uppercase;
	color: #899bbd;
	font-weight: 600;
	margin: 10px 0 5px 15px;
}

.sidebar-nav .nav-link {
	display: flex;
	justify-content: space-between;
	font-size: 15.5px;
	font-weight: 500;
	color: #0c0b0db3;
	transition: 0.3s;
	/* background: #fffbf6; */
	padding: 10px 15px;
	border-radius: 4px;
	font-family: jost;
}

.sidebar-nav .nav-link i {
	font-size: 18px;
	margin-right: 10px;
	color: #0c0b0db3;
}

.sidebar-nav .nav-link.collapsed {
	color: #0c0b0db3;
	/* background: #fff; */
}

.sidebar-nav .nav-link.collapsed i {
	color: #0c0b0db3;
}

.sidebar-nav .nav-link span {
	font-weight: 900;
}

.sidebar-nav .nav-link:hover {
	/* color: #ff6f3c !important; */
	background: #efe8f6b3;
}

.sidebar-nav .nav-link:hover i {
	color: #0c0b0db3 !important;
}

.sidebar-nav .nav-link .bi-chevron-down {
	margin-right: 0;
	transition: transform 0.2s ease-in-out;
}

.sidebar-nav .nav-link:not(.collapsed) .bi-chevron-down {
	transform: rotate(90deg);
}

.sidebar-nav .nav-content {
	padding: 5px 0 0 0;
	margin: 0;
	list-style: none;
}

.sidebar-nav .nav-content a {
	display: flex;
	align-items: center;
	font-size: 16px;
	font-weight: 700;
	color: #0c0b0db3;
	transition: 0.3s;
	padding: 10px 0 10px 40px;
	font-family: jost;
}

.sidebar-nav .nav-content a i {
	font-size: 10px;
	margin-right: 8px;
	line-height: 0;
	border-radius: 50%;
}

/* .sidebar-nav .nav-content a:hover, */
.sidebar-nav .nav-content a.active {
	color: #4154f1;
}

.sidebar-nav .nav-content a.active i {
	background-color: #4154f1;
}

/* Page Title */
.pagetitle {
	margin-bottom: 10px;
}

.pagetitle h1 {
	font-size: 24px;
	margin-bottom: 0;
	font-weight: 600;
	color: #005689;
}

.breadcrumb {
	background: none;
}

.breadcrumb-title {
	padding: 0;
	font-family: jost;
	font-weight: 700;
	color: #ff6f3c;
	text-decoration: underline;
}

/* Main section */
main {
	margin-top: 10px;
	margin-left: 250px;
	padding: 20px;
}

.property-container1 {
	display: flex;
	width: 100%;
}

.property-card1 {
	width: 100%;
	/* margin-left: 15%;
	margin-right: auto; */
	margin-top: 10px;
	border: 1px solid #ddd;
	border-radius: 12px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
	overflow: hidden;
	font-family: 'Segoe UI', sans-serif;
	background-color: #fff;
}

.image-wrapper {
	display: flex;
	justify-content: center;
	align-items: center;
	padding: 20px;
}

.image-wrapper img {
	width: 100%;
	height: 500px;
	object-fit: cover;
	border-radius: 10px 10px 0 0; /* Rounded top only */
	display: block;
}

/* profile */
.title-with-profile {
	display: flex;
	align-items: center;
	gap: 10px;
	margin-bottom: 10px;
}

.title-with-profile .profile-pic {
	width: 130px;
	height: 130px;
	border-radius: 50%;
	object-fit: cover;
}

.title-with-profile .title {
	font-family: 'Jost', sans-serif;
	font-size: 18px;
	font-weight: 600;
	color: #1e293b;
}

/*  */
.customer-card {
	display: flex;
	align-items: center;
	background-color: #fff;
	border-radius: 12px;
	padding: 20px;
	gap: 20px;
}

/* Profile Image */
.profile-img {
	width: 120px;
	height: 120px;
	border-radius: 50%;
	object-fit: cover;
}

/* Customer Details Text */
.customer-details {
	flex: 1;
}

.customer-name {
	font-size: 24px;
	margin: 0;
	color: #222;
}

.customer-state {
	font-size: 14px;
	color: #666;
	margin-top: 4px;
	margin-bottom: 10px;
}

.customer-actions {
	display: flex;
	gap: 20px;
	margin-left: auto;
	margin-right: 50px;
}

.action-btn {
	background-color: #f1f3f5;
	border: none;
	border-radius: 8px;
	padding: 8px 10px;
	font-size: 16px;
	color: #555;
	cursor: pointer;
	transition: background-color 0.2s ease-in-out;
}

.action-btn:hover {
	background-color: #afa8a8;
}

/*  contact 
.info-row {
	display: flex;
	justify-content: space-between;
	flex-wrap: wrap;
	margin-top: 25px;
	margin-left: 10px;
	gap: 20px;
}

.info-box {
	background-color: #f7f7f7;
	border-radius: 10px;
	padding: 15px;
	min-width: 250px;
	flex: 1;
	 box-shadow: 0 0 5px rgba(0,0,0,0.05); 
}

.info-box label {
	font-weight: bold;
	font-size: 18px;
	color: #333;
}

.info-box p {
	margin-top: 6px;
	font-size: 16px;
	color: #555;
}

.status {
	display: block;
	padding: 5px 12px;
	font-size: 14px;
	font-weight: 600;
	border-radius: 20px;
	width: fit-content;
	color: white;
	background-color: #28a745;  Green color 
	box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
	font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}
 */

/* New portion start */
.info-row {
	display: flex;
	justify-content: space-between;
	flex-wrap: wrap;
	margin-top: 25px;
	margin-left: 10px;
	gap: 10px;
}

.info-box {
	border-radius: 10px;
	padding: 15px;
	min-width: 250px;
	flex: 1;
}

.info-box label {
	font-weight: bold;
	display: block;
	margin-bottom: 5px;
	padding-left: 25px;
	position: relative;
}

.info-box1 {
	border-radius: 10px;
	padding: 15px;
	min-width: 250px;
	flex: 1;
}

.info-box1 label {
	font-weight: bold;
	display: block;
	margin-bottom: 5px;
	padding-left: 0px;
	position: relative;
}

.info-box p, .info-box span {
	margin: 0;
}

.info-box1 p, .info-box1 span {
	margin: 0;
}

.phone-text {
	color: blue;
	font-weight: bold;
}

.info-box.email label::before {
	content: "\2709";
	position: absolute;
	left: 0;
	color: #007bff;
}

.info-box.phone label::before, .info-box.alt-phone label::before {
	content: "\260E";
	position: absolute;
	left: 0;
	color: #007bff;
}

.info-box.location label::before {
	content: "\1F4CD";
	position: absolute;
	left: 0;
	color: red;
}

.info-box.status1 label::before {
	content: "\2714";
	position: absolute;
	left: 0;
	color: green;
}

.status {
	display: block;
	padding: 5px 12px;
	font-size: 14px;
	font-weight: 600;
	border-radius: 20px;
	width: fit-content;
	color: white;
	background-color: #28a745;
	box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
	font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

.info-box.property label::before {
	content: "\1F3E0";
	position: absolute;
	left: 0;
	color: #007bff;
}

.info-box.id label::before {
	content: "\1F4B0";
	position: absolute;
	left: 0;
	color: #007bff;
}

/* View button */
.view-btn {
	background: #007bff;
	color: white;
	border: none;
	padding: 4px 8px;
	font-size: 12px;
	border-radius: 4px;
	margin-left: 0px;
	cursor: pointer;
}

.view-btn:hover {
	background: #0056b3;
}

/* Popup styling */
.popup {
	display: none;
	position: fixed;
	z-index: 1000;
	left: 0;
	top: 0;
	width: 100%;
	height: 100%;
	background: rgba(0, 0, 0, 0.6);
	opacity: 0;
	transition: opacity 0.3s ease;
}

.popup.show {
	display: block;
	opacity: 1;
}

.popup-content {
	background: white;
	margin: 8% auto;
	padding: 20px;
	border-radius: 8px;
	width: 80%;
	max-width: 600px;
	max-height: fit-content;
	position: relative;
}

.popup-content img {
	width: 100%;
	height: 100%;
	border-radius: 5px;
}

.close {
	position: absolute;
	top: 10px;
	right: 15px;
	font-size: 24px;
	cursor: pointer;
	color: red;
}

.btn-group1 {
	margin-top: 10px;
	display: flex;
	margin-right: 20px;
	margin-bottom: 20px;
	justify-content: flex-end;
	gap: 8px;
}

.approve-btn {
	background: #28a745;
	color: white;
	border: none;
	min-width: 100px;
	padding: 6px 12px;
	border-radius: 4px;
	cursor: pointer;
}

.reject-btn {
	background: #dc3545;
	color: white;
	border: none;
	min-width: 100px;
	padding: 6px 12px;
	border-radius: 4px;
	cursor: pointer;
}

.approve-btn:hover {
	background: #218838;
}

.reject-btn:hover {
	background: #c82333;
}
/* End New portion */
/* card */
.card-container {
	display: flex;
	justify-content: space-between;
	gap: 40px;
	margin-left: 15%;
	margin-right: 20px;
	margin-top: 30px;
	flex-wrap: wrap;
}

.lead-card {
	flex: 2;
	text-align: center;
	border: 2.5px solid #383636;
	border-radius: 12px;
	padding: 20px 10px;
	box-shadow: 0 3px 8px rgba(0, 0, 0, 0.05);
	min-width: 100px;
	min-height: 150px;
	justify-content: center;
	align-items: center;
	display: flex;
	flex-direction: column;
	transition: all 0.3s ease;
}

.lead-card1 {
	flex: 2;
	text-align: center;
	border: 2.5px solid #1919a8;
	border-radius: 12px;
	padding: 20px 10px;
	box-shadow: 0 3px 8px rgba(0, 0, 0, 0.05);
	min-width: 100px;
	min-height: 150px;
	justify-content: center;
	align-items: center;
	display: flex;
	flex-direction: column;
	transition: all 0.3s ease;
}

.lead-card h3 {
	margin: 0;
	font-size: 20px;
	font-weight: 600;
}

.lead-card p {
	margin-top: 6px;
	font-size: 18px;
	color: #333;
}

.lead-card:hover {
	box-shadow: 0 4px 15px rgba(0, 0, 0, 0.15);
}

.total-deal-card {
	flex: 1;
	background-color: #e0e8ef;
	color: rgb(0, 0, 0);
	font-size: 18px;
	font-weight: bold;
	text-align: center;
	padding: 20px;
	border-radius: 12px;
	border: 2.5px solid #1919a8;
	box-shadow: 0 3px 10px rgba(0, 0, 0, 0.1);
}
</style>
</head>

<body>
	<!-- main section -->
	<jsp:include page="sideNav.jsp"></jsp:include>
	<jsp:include page="header.jsp"></jsp:include>
	<main>
		<input type="hidden" id="amId" name="amId">
		<h2 class="section-heading1">Customer Overview</h2>

		<div class="property-container1">
			<div class="property-card1">

				<!--  Property Image 
				<div class="image-wrapper">
					<img
						src="https://images.unsplash.com/photo-1600585154340-be6161a56a0c"
						alt="Property Image">
				</div> -->

				<!-- Customer Profile -->
				<div class="customer-card">
					<img id="profileImage" src=""
						alt="Profile Picture" class="profile-img" />

					<div class="customer-details">
						<div id="customerName" class="customername">--</div>
						<p id="customerState" class="customerstate">--</p>
					</div>

					<div class="customer-actions">
						<button class="action-btn">
							<i class="fas fa-pen"></i>
						</button>
						<button class="action-btn">
							<i class="fas fa-share-nodes"></i>
						</button>
					</div>
				</div>

				<!-- new portion -->
				<div class="info-row">
					<div class="info-box email">
						<label>Email Address</label>
						<p id="customerEmail">--</p>
					</div>
					<div class="info-box phone">
						<label>Phone Number</label>
						<p id="customerPhone">--</p>
					</div>
					<div class="info-box alt-phone">
						<label>Alternate Phone</label>
						<p id="customerAltPhone">--</p>
					</div>
					<div class="info-box location">
						<label>Location</label>
						<p id="customerLocation">--</p>
					</div>
				</div>

				<div class="info-row">
					<div class="info-box1 status1">
						<label>Status</label> <span id="customerStatus" class="status">--</span>
					</div>
					<div class="info-box1 industry">
						<label>Industry Focus</label>
						<p id="industryFocus">--</p>
					</div>
					<div class="info-box property">
						<label>Property Focus</label>
						<p id="propertyFocus">--</p>
					</div>
					<div class="info-box id">
						<label>AM ID</label>
						<p id="amIdDisplay">--</p>
					</div>
				</div>

				<div class="info-row">
					<div class="info-box1 status1">
						<label>Aadhar Card</label>
						<button class="view-btn"
							onclick="openPopup('http://103.14.99.198:8082/PropSarthiProject/images/AreaAdmin_aadharCardPhoto_9.jpeg')">View</button>
					</div>
					<div class="info-box1 industry">
						<label>RERA Certificate</label>
						<button class="view-btn"
							onclick="openPopup('http://103.14.99.198:8082/PropSarthiProject/images/AreaAdmin_aadharCardPhoto_9.jpeg')">View</button>
					</div>
				</div>

				<!-- Popup -->
				<div id="popup" class="popup">
					<div class="popup-content">
						<span class="close" onclick="closePopup()">&times;</span> <img
							id="popupImage" src="" alt="Document">
					</div>
				</div>

				<div class="btn-group1">
					<button class="approve-btn" id="approveBtn">Approve</button>
					<button class="reject-btn" id="rejectBtn">Reject</button>
				</div>


			</div>
		</div>

	</main>

	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

	<script>
	$(document).ready(function () {
	    const urlParams = new URLSearchParams(window.location.search);
	    const amId = urlParams.get('amId');

	    if (!amId) {
	        alert("No Area Master ID provided.");
	        return;
	    }

	    $('#amId').val(amId);

	    $.ajax({
	        url: "/PropSarthiProject/api/AreaAdmin/GetByAmId/" + encodeURIComponent(amId),
	        method: "GET",
	        success: function (response) {
	            console.log("Full API Response:", response);

	            if (response.status && response.data) {
	                const areaAdmin = response.data;
	                const imageBasePath = "http://103.14.99.198:8082/PropSarthiProject/images";

	                console.log("imageBasePath Response:", imageBasePath);
	                // Profile Image
	                if (imageBasePath && areaAdmin.photo) {
	                    $("#profileImage")
	                        .attr("src", `${imageBasePath}/${areaAdmin.photo}`)
	                        .on("error", function () { $(this).attr("src", ""); });
	                }

	                // Basic Info
	                $("#customerName").text(areaAdmin.name || "--");
	                $("#customerState").text(areaAdmin.stateName || "--");
	                $("#customerEmail").text(areaAdmin.email || "--");
	                $("#customerPhone").text(areaAdmin.mobile || "--");
	                $("#customerAltPhone").text(areaAdmin.mobileAlt || "--");

	                // Location
	                let locationText = areaAdmin.area || "";
	                if (areaAdmin.districtName) {
	                    locationText += (locationText ? ", " : "") + areaAdmin.districtName;
	                }
	                $("#customerLocation").text(locationText || "--");

	                // Status
	                $("#customerStatus").text(areaAdmin.isActive === "Y" ? "Available" : "Inactive");

	                // Additional Fields
	                $("#industryFocus").text(areaAdmin.industryFocus || "--");
	                $("#propertyFocus").text(areaAdmin.propertyFocus || "--");
	                $("#amIdDisplay").text(areaAdmin.amId || "--");

	                // Aadhar Card Photo
	                if (areaAdmin.aadharCardPhoto) {
	                    $("#aadharCardPhoto")
	                        .attr("src", `${imageBasePath}/${areaAdmin.aadharCardPhoto}`)
	                        .on("error", function () { $(this).attr("src", " "); });
	                }

	                // RERA Certificate Photo
	                if (areaAdmin.reraCertificationPhoto) {
	                    $("#reraCertificationPhoto")
	                        .attr("src", `${imageBasePath}/${areaAdmin.reraCertificationPhoto}`)
	                        .on("error", function () { $(this).attr("src", " "); });
	                }
	            } else {
	                alert("areaAdmin not found.");
	            }
	        },
	        error: function (xhr) {
	            console.error("Error fetching areaAdmin data:", xhr);
	            alert("Error fetching data.");
	        }
	    });
	});
	</script>

	<script>
	$("#approveBtn").click(function () {
	    const urlParams = new URLSearchParams(window.location.search);
	    const amId = urlParams.get('amId'); // From URL
	    const adminId = amId; // From hidden or input field
	    const status = "N"; // Approve

	    if (!amId || !adminId) {
	        alert("IDs are missing!");
	        return;
	    }

	    $.ajax({
	        url: '/PropSarthiProject/api/AreaAdmin/updateAreaAdminStatus/' + encodeURIComponent(amId)
	             + '?adminId=' + encodeURIComponent(adminId)
	             + '&status=' + encodeURIComponent(status),
	        type: 'PUT',
	        success: function (response) {
	            console.log("API Response:", response);
	            if (response && response.status) {
	                alert(response.message);
	            } else {
	                alert("Something went wrong!");
	            }
	        },
	        error: function (xhr) {
	            console.error("Error:", xhr);
	            alert("Error while approving Area Admin");
	        }
	    });
	});

</script>

<script>

$("#rejectBtn").click(function () {
    const urlParams = new URLSearchParams(window.location.search);
    const amId = urlParams.get('amId');  // from URL ?amId=PAM1

    if (!amId) {
        alert("amId not found in URL");
        return;
    }

    // Step 1: Get numeric ID from amId
    $.get("/PropSarthiProject/api/AreaAdmin/GetByAmId/" + amId, function (response) {
        let id =(response.data?.id); 
        if (!id) {
            alert("Area Admin not found!");
            return;
        }

        // Step 2: Confirm and delete by ID
        if (!confirm("Are you sure you want to delete Area Admin with ID " + id + "?")) {
            return;
        }

        $.ajax({
            url: '/PropSarthiProject/api/AreaAdmin/deleteAreaAdmin/' + id,
            type: 'DELETE',
            success: function (response) {
                if (response.success) {
                    alert(response.message);
                    window.location.href = "/PropSarthiProject/pendingAreaMaster";
                } else {
                    alert("Failed: " + response.message);
                }
            },
            error: function (xhr) {
                alert("Error deleting Area Admin: " + xhr.responseText);
            }
        });
    }).fail(function () {
        alert("Invalid amId: " + amId);
    });
});

</script>

 <script>
  // new portion start
// Popup functionality
  // Open the popup with the given image
function openPopup(imageSrc) {
  const popup = document.getElementById("popup");
  const popupImage = document.getElementById("popupImage");

  popupImage.src = imageSrc;
  popup.style.display = "flex";
  
  // Small fade-in animation
  setTimeout(() => {
    popup.classList.add("show");
  }, 10);
}

// Close the popup
function closePopup() {
  const popup = document.getElementById("popup");
  popup.classList.remove("show");
  
  // Wait for animation to finish before hiding
  setTimeout(() => {
    popup.style.display = "none";
    document.getElementById("popupImage").src = "";
  }, 200);
}

// Close popup when clicking outside the image
document.getElementById("popup").addEventListener("click", function (e) {
  if (e.target === this) {
    closePopup();
  }
});
// end of new portion

</script>

	<script src="js/adminscript.js"></script>
	
	
</body>

</html>