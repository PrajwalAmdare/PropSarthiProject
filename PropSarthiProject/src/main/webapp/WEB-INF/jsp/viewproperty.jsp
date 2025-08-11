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
<link rel="stylesheet" href="admin.css" />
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
	margin-top: 70px;
	padding: 20px;
	margin-left: 250px;
}

.view-container {
	display: flex;
	/* background-color: red; */
	width: 100%;
	gap: 10px
}

.view-card {
	width: 70%;
	/* margin-left: 15%; 
  margin-right: auto; */
	/* margin-top: 60px; */
	border: 1px solid #ddd;
	border-radius: 12px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
	overflow: hidden;
	font-family: 'Segoe UI', sans-serif;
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
	border-radius: 10px;
	display: block;
}

.view-card .content-view {
	padding: 20px;
}

.view-card .title-view {
	font-size: 23px;
	font-weight: bold;
	color: #333;
	margin-bottom: 10px;
}

.view-card .description {
	font-size: 15px;
	color: #666;
	line-height: 1.5;
}

.title1-view {
	font-size: 16px;
	font-weight: normal;
	display: flex;
	align-items: center;
}

.status-badge {
	display: inline-block;
	background-color: #d0ecff; /* Light blue */
	color: #005a8d;
	padding: 6px 12px;
	border-radius: 8px;
	margin-top: 6px;
	font-size: 16px;
	font-weight: 500;
	align-items: center;
	gap: 6px;
}

.status-badge i {
	margin-right: 6px;
}

.description-view {
	font-size: 14px;
	color: #444;
	margin-top: 8px;
	line-height: 1.5;
}

.description1-view {
	font-size: 18px;
	color: #444;
	margin-top: 8px;
	line-height: 1.5;
}

.price-row-view {
	display: flex;
	justify-content: flex-end;
	align-items: flex-end;
}

.price-text-view {
	text-align: right;
}

.description-price-view {
	font-size: 15px;
	color: #333;
	margin: 0;
}

.price-view {
	font-size: 22px;
	color: #007BFF;
	font-weight: bold;
}

.long-description {
	font-size: 16px;
	color: #444;
	margin-top: 8px;
	line-height: 1.5;
}
/* side card */
.side-card {
	width: 35%;
	/* margin-left: 10px;
  margin-right: auto; */
	background-color: blue;
	border: 1px solid #ddd;
	border-radius: 12px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
	overflow: hidden;
	padding: 20px;
	font-family: 'Segoe UI', sans-serif;
	background-color: #fff;
}

.side-card-title {
	font-size: 22px;
	font-weight: 600;
	margin-bottom: 20px;
	color: #333;
	font-family: 'Jost', sans-serif;
	margin-top: 10px;
}

.details-grid {
	display: flex;
	flex-direction: column;
	gap: 25px;
}

.detail-item {
	display: flex;
	flex-direction: column;
}

.label {
	font-weight: 600;
	color: #444;
}

.value {
	color: #666;
}

.view-details {
	margin-top: 20px;
}

.view-details a {
	text-decoration: none;
	color: #8C57FF;
	font-weight: 600;
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

/* photo */
.photo-gallery-view {
	background-color: #fff;
	border: 1px solid #ddd;
	border-radius: 12px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
	padding: 20px;
	margin-top: 30px;
	position: relative;
	overflow: hidden;
	min-height: 350px;
	width: 100%;
	/* margin-left: 15%;
	margin-right: auto; */
}

.photo-track {
	display: flex;
	transition: 0.5s;
	overflow-x: auto;
	scroll-behavior: smooth;
	scrollbar-width: none; /* For Firefox */
}

.photo-track::-webkit-scrollbar {
	display: none;
}

.photo-track img {
	width: 300px;
	height: 300px;
	object-fit: cover;
	border-radius: 12px;
	margin-right: 20px;
}

.scroll-btn {
	position: absolute;
	top: 50%;
	transform: translateY(-50%);
	background-color: #fff;
	border: none;
	border-radius: 50%;
	width: 35px;
	height: 35px;
	box-shadow: 0 2px 6px rgba(0, 0, 0, 0.2);
	cursor: pointer;
	z-index: 10;
}

.scroll-btn.left {
	left: 10px;
}

.scroll-btn.right {
	right: 10px;
}

/*  */
.view-card.feature-card-view {
	padding: 25px;
	border: 1px solid #ddd;
	border-radius: 12px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
	background-color: #fff;
	font-family: 'Segoe UI', sans-serif;
	width: 100%;
	/* margin-left: 15%;*/ */
		/* margin-right: auto; */
	margin-top: 40px;
}

.view-card.feature-card-view h3 {
	font-size: 20px;
	font-weight: bold;
	margin-bottom: 20px;
}

.feature-list-view {
	display: grid;
	grid-template-columns: repeat(3, 1fr);
	gap: 12px 30px;
	list-style: none;
	padding: 0;
	margin: 0;
}

.feature-list li {
	display: flex;
	align-items: center;
	font-size: 16px;
	color: #333;
}

.check-icon {
	width: 18px;
	height: 18px;
	border-radius: 50%;
	background-color: #709ee7; /* Blue color */
	color: #fff;
	font-size: 12px;
	display: inline-flex;
	align-items: center;
	justify-content: center;
	margin-right: 10px;
	font-weight: bold;
}

.check-icon::before {
	content: "\2714"; /* Unicode check mark */
}
</style>


</head>


<body>

	<jsp:include page="sideNav.jsp"></jsp:include>
	<jsp:include page="header.jsp"></jsp:include>
	<!-- main section -->

	<main>

		<!-- <input type="hidden" id="id" name="id"> -->
		<div class="view-container">
			<div class="view-card">
				<div class="image-wrapper">
					<img
						src="https://images.unsplash.com/photo-1600585154340-be6161a56a0c"
						alt="Property Image">
				</div>

				<div class="content-view">
					<div class="title-view">98AB Alexander Court, London</div>
					<div class="title1-view">
						<i class="fa-solid fa-location-dot"
							style="color: #8C57FF; margin-right: 6px;"></i> <span
							style="font-weight: normal;">45 Connor St. London, 44523</span>
					</div>
					<div class="price-row-view">
						<div class="price-text-view">
							<p class="description-price-view">Price Range</p>
							<span class="price-view">&#8377; 75,00,000 - 85,00,000</span>
						</div>
					</div>

					<div class="status-badge">
						<i class="fa-solid fa-tools"></i> Under Construction
					</div>

					<p class="description-view">Completion by Mar, 2026</p>

					<p class="description1-view">3 BHK</p>

					<p class="long-description">
					<h4>
						<strong>Description</strong>
					</h4>
					<p>This luxurious 3 BHK apartment offers spacious interiors,
						modern amenities, and a prime location in the heart of the city.
						Designed with attention to detail, the unit features high
						ceilings, large windows for ample natural light, and top-quality
						fittings. Ideal for families looking for comfort, convenience, and
						a prestigious address. Lorem ipsum dolor sit, amet consectetur
						adipisicing elit. Odit, eveniet corrupti tenetur, ratione voluptas
						iusto commodi sit totam soluta, repellendus doloremque. Facere
						fuga exercitationem voluptatum saepe nihil expedita et iusto?</p>

				</div>
			</div>

			<!-- side card -->
			<div class="side-card">
				<h3 class="side-card-title">Property Details</h3>
				<div class="details-grid">
					<div class="detail-item">
						<span class="label">Layout:</span> <span class="value"
							id="layoutValue"></span>
					</div>

					<div class="detail-item">
						<span class="label">Super Built-up Area:</span> <span
							class="value" id="superBuiltupAreaValue"></span>
					</div>
					<div class="detail-item">
						<span class="label">Possesion Type :</span> <span class="value"
							id="constructionStatusValue"></span>
					</div>
					<div class="detail-item">
						<span class="label">Water Source:</span> <span class="value"
							id="waterSourceValue"></span>
					</div>
					<div class="detail-item">
						<span class="label">BHK:</span> <span class="value"
							id="floorValue"></span>
					</div>
					<div class="detail-item">
						<span class="label">Owner5ship</span> <span class="value"
							id="ownershipTypeValue"></span>
					</div>
					<div class="detail-item">
						<span class="label">Furnish type</span> <span class="value"
							id="furnishingStatusValue"></span>
					</div>

				</div>
			</div>

		</div>

		<!-- photo -->
		<div class="photo-gallery-view">
			<button class="scroll-btn left" onclick="scrollGallery(-1)">&#10094;</button>
			<div class="photo-track" id="galleryTrack2">
				<img
					src="https://images.unsplash.com/photo-1580587771525-78b9dba3b914"
					alt="Gallery 1"> <img
					src="https://images.unsplash.com/photo-1600585154340-be6161a56a0c"
					alt="Gallery 2"> <img src="cityview.jpg" alt="Gallery 3">
				<img src="https://images.unsplash.com/photo-1554995207-c18c203602cb"
					alt="Gallery 4"> <img
					src="https://images.unsplash.com/photo-1554995207-c18c203602cb"
					alt="Gallery 5">
			</div>
			<button class="scroll-btn right" onclick="scrollGallery(1)">&#10095;</button>
		</div>


		<!--  -->
		<div class="view-card feature-card-view" style="margin-top: 20px">
			<h3>Amenities</h3>
			<ul class="feature-list-view">
				<li><span class="check-icon"></span> Swimming pool</li>
				<li><span class="check-icon"></span> Terrace</li>
				<li><span class="check-icon"></span> GYM</li>
				<li><span class="check-icon"></span> 24 hour water facility</li>
				<li><span class="check-icon"></span> Wi-fi</li>
				<li><span class="check-icon"></span> Air conditioning</li>
				<li><span class="check-icon"></span> 24 hour water facility</li>
				<li><span class="check-icon"></span> Wi-fi</li>
				<li><span class="check-icon"></span> Air conditioning</li>

			</ul>
		</div>

		<div class="view-card feature-card-view" style="margin-top: 20px">
			<h3>Landmark</h3>
			<ul class="feature-list-view">
				<li><span class="check-icon"></span> University</li>
				<li><span class="check-icon"></span> Market Area</li>
				<li><span class="check-icon"></span> GYM</li>
				<li><span class="check-icon"></span> College</li>
				<li><span class="check-icon"></span> Ground</li>
				<li><span class="check-icon"></span> Ground</li>


			</ul>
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

	<script src="js/viewProperty.js"></script>



	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

	<script src="js/adminscript.js"></script>

</body>

</html>