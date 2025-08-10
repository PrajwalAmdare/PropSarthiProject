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
<title>Enquiries</title>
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
































1






























;
}
0
































%
{
opacity
































:
































0






























;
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
































1






























;
}
0
































%
{
opacity
































:
































0






























;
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
	margin-left: 10px;
	padding: 20px;
}

.property-container1 {
	display: flex;
	width: 100%;
}

.property-card1 {
	width: 85%;
	margin-left: 15%;
	margin-right: auto;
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

/* contact */
.info-row {
	display: flex;
	justify-content: space-between;
	flex-wrap: wrap;
	margin-top: 25px;
	margin-left: 10px;
	gap: 20px;
}

.info-box {
	/* background-color: #f7f7f7; */
	border-radius: 10px;
	padding: 15px;
	min-width: 250px;
	flex: 1;
	/* box-shadow: 0 0 5px rgba(0,0,0,0.05); */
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
	background-color: #28a745; /* Green color */
	box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
	font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

/* card */
.card-container {
	display: flex;
	justify-content: space-between;
	gap: 40px;
	/* margin-left: 15%; */
	margin-right: 20px;
	margin-top: 30px;
	flex-wrap: wrap;
}

.lead-card {
	flex: 2;
	/* text-align: center; */
	border: 2.5px solid #383636;
	border-radius: 12px;
	padding: 20px 10px;
	box-shadow: 0 3px 8px rgba(0, 0, 0, 0.05);
	min-width: 100px;
	min-height: 150px;
	/* justify-content: center;
	align-items: center;
	display: flex;
	flex-direction: column; */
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

.extralabelstyle {
	font-weight: bold;
	font-size: 18px;
	color: #333;
}
</style>
</head>


<body>


	<!-- main section -->
	<jsp:include page="sideNav.jsp"></jsp:include>
	<jsp:include page="header.jsp"></jsp:include>
	<main>
		<input type="hidden" id="areaAdminId" name="areaAdminId">
		<h2 class="section-heading1">View Enquiry</h2>
		<div class="property-container1">
			<div class="property-card1">
				<div class="image-wrapper">
					<img
						src="https://images.unsplash.com/photo-1600585154340-be6161a56a0c"
						alt="Property Image">
				</div>
				<div class="customer-card">
					<img id="profileImage"
						src="https://img.freepik.com/free-photo/bohemian-man-with-his-arms-crossed_1368-3542.jpg"
						alt="Profile Picture" class="profile-img" />


					<div class="customer-details">
						<div id="customerName" class="customername" style="font-weight: bold; font-size: 18px;">--</div>
						<p id="customerState" class="customerstate" style="font-weight: bold; font-size: 18px;">--</p>
					</div>
					<div class="info-box">
						<label>Agent Name</label> <span id="agentName" class="status">--</span>
					</div>
					<div class="info-box">
						<label>Status</label> <span id="customerStatus" class="status">--</span>
					</div>

				</div>

				<div class="info-row">
					<div class="info-box">
						<label>Email Address</label>
						<p id="customerEmail">--</p>
					</div>
					<div class="info-box">
						<label>Phone Number</label>
						<p id="customerPhone">--</p>
					</div>
					<div class="info-box">
						<label>Location</label>
						<p id="customerLocation">--</p>
					</div>

				</div>


				<div class="card-container">
					<div class="lead-card hot-lead">
						<label class="extralabelstyle" style="color: blue">Property
							Details</label>

						<div
							style="display: flex; justify-content: space-between; margin-top: 15px">
							<div style="display: flex; flex-direction: column">
								<label class="extralabelstyle">Category</label> <label
									id="propertyCategory">--</label>
							</div>
							<div style="display: flex; flex-direction: column">
								<label class="extralabelstyle">Category Type</label> <label
									id="propertyCategoryType">--</label>
							</div>
							<div style="display: flex; flex-direction: column">
								<label class="extralabelstyle">Possession Status</label> <label
									id="propertyPossessionStatus">--</label>
							</div>
						</div>

						<div style="display: flex; justify-content: space-between;">
							<div style="display: flex; flex-direction: column">
								<label class="extralabelstyle">Title</label> <label
									id="propertyTitle">--</label>
							</div>
							<div style="display: flex; flex-direction: column">
								<label class="extralabelstyle">Location</label> <label
									id="propertyLocation">--</label>
							</div>
							<div style="display: flex; flex-direction: column">
								<label class="extralabelstyle">Price</label> <label
									id="propertyPrice">--</label>
							</div>
						</div>


					</div>
				</div>



			</div>
		</div>

		

	</main>

	<script>
  function scrollGallery(direction) {
    const galleries = document.querySelectorAll('.photo-track');
    galleries.forEach(gallery => {
      gallery.scrollBy({
        left: direction * 300,
        behavior: 'smooth'
      });
    });
  }
</script>


	<script>
  function showTab(tab) {
    const edit = document.getElementById('edit-section');
    const security = document.getElementById('security-section');
    const buttons = document.querySelectorAll('.tab-button');

    buttons.forEach(btn => btn.classList.remove('active'));

    if (tab === 'edit') {
      edit.style.display = 'block';
      security.style.display = 'none';
      buttons[0].classList.add('active');
    } else {
      edit.style.display = 'none';
      security.style.display = 'block';
      buttons[1].classList.add('active');
    }
  }
</script>

	<script>
  const values = [40, 30, 20, 10, 15, 25, 45, 35]; // 8 segments
  const total = values.reduce((sum, val) => sum + val, 0);

  let angles = [];
  let currentAngle = 0;
  values.forEach(val => {
    const angle = (val / total) * 360;
    angles.push(currentAngle + angle);
    currentAngle += angle + 1; // +1 for white gap
  });

  const chart = document.getElementById('chart');
  chart.style.setProperty('--a', ${angles[0]}deg);
  chart.style.setProperty('--b', ${angles[1]}deg);
  chart.style.setProperty('--c', ${angles[2]}deg);
  chart.style.setProperty('--d', ${angles[3]}deg);
  chart.style.setProperty('--e', ${angles[4]}deg);
  chart.style.setProperty('--f', ${angles[5]}deg);
  chart.style.setProperty('--g', ${angles[6]}deg);
  chart.style.setProperty('--h', ${angles[7]}deg);

  const percent = Math.round((values[0] / total) * 100);
  // document.getElementById('centerText').textContent = ${percent}%;
</script>

	<script>
  function toggleMenu() {
    const menu = document.getElementById('menu');
    menu.style.display = menu.style.display === 'block' ? 'none' : 'block';
  }

  // Close the menu if clicked outside
  document.addEventListener('click', function(event) {
    const menu = document.getElementById('menu');
    const button = document.querySelector('.menu-button');
    if (!menu.contains(event.target) && !button.contains(event.target)) {
      menu.style.display = 'none';
    }
  });

  // price range logic
  const minR = document.getElementById("minRange");
const maxR = document.getElementById("maxRange");
const minV = document.getElementById("minValue");
const maxV = document.getElementById("maxValue");
const track = document.querySelector(".slider-track");

function updateSlider() {
  let minVal = parseFloat(minR.value);
  let maxVal = parseFloat(maxR.value);

  if (minVal > maxVal - 1) {
    minR.value = maxVal - 1;
    minVal = maxVal - 1;
  }
  if (maxVal < minVal + 1) {
    maxR.value = minVal + 1;
    maxVal = minVal + 1;
  }

  minV.textContent = minVal.toFixed(2);
  maxV.textContent = maxVal.toFixed(2);

  const minPercent = (minVal / minR.max) * 100;
  const maxPercent = (maxVal / maxR.max) * 100;

  track.style.left = minPercent + "%";
  track.style.width = (maxPercent - minPercent) + "%";
}

minR.addEventListener("input", updateSlider);
maxR.addEventListener("input", updateSlider);

updateSlider();


</script>

	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

	<script>
	$(document).ready(function () {
		  const urlParams = new URLSearchParams(window.location.search);
		  const areaAdminId = urlParams.get('areaAdminId');

		  if (!areaAdminId) {
		    alert("No Area Admin ID provided.");
		    return;
		  }

		  // Fetch data from Leads API with areaAdminId as query param
		  $.ajax({
		    url: `/PropSarthiProject/api/Leads/getLeadsByAreaAdmin`,
		    method: "GET",
		    data: { areaAdminId: areaAdminId },
		    success: function (response) {
		      console.log("Leads API Response:", response);

		      if (response.status && Array.isArray(response.data) && response.data.length > 0) {
		        const lead = response.data[0];
		        const customer = lead?.inquiry?.customer || {};
		        const inquiry = lead?.inquiry || {};
		        const property = inquiry?.property || {};

		        // 👤 Customer Details
		        $("#customerName").text(customer.name || '--');
		        $("#customerState").text(customer.adrs || '--');
		        $("#customerEmail").text(customer.email || '--');
		        $("#customerPhone").text(customer.mobile || '--');
		        $("#customerLocation").text(property.location || '--');
		        $("#customerStatus").text(lead.status || '--');
		        
		        $("#agentName").text(lead.assignedAgentName || '--');

		        // 🏠 Property Details
		        $("#propertyTitle").text(property.title || '--');
		        $("#propertyLocation").text(property.location || '--');
		        $("#propertyPrice").text(property.price || '--');
		        $("#propertyCategory").text(inquiry.category || '--');
		        $("#propertyCategoryType").text(inquiry.categoryType || '--');
		        $("#propertyPossessionStatus").text(inquiry.possessionStauts || '--');

		      } else {
		        alert("No leads found for Area Admin ID: " + areaAdminId);
		      }
		    },
		    error: function (xhr) {
		      console.error("Error fetching data:", xhr.responseText);
		      alert("Failed to fetch lead details: " + xhr.status + " " + xhr.statusText);
		    }
		  });
		});

	</script>

	<script src="js/adminscript.js"></script>
</body>

</html>