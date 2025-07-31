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

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

<!-- Select2 CSS -->
<link
	href="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/css/select2.min.css"
	rel="stylesheet" />

<!-- Select2 JS -->
<script
	src="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/js/select2.min.js"></script>

<title>sold Properties</title>
<link rel="stylesheet" href="css/admin.css" />
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link href="https://fonts.googleapis.com/css2?family=Jost&display=swap"
	rel="stylesheet">

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" />


</head>
<body>
	<jsp:include page="sideNav.jsp"></jsp:include>
	<jsp:include page="header.jsp"></jsp:include>
	<main id="main" class="main">
		<div class="main-container">
			<div class="section-header">
				<select class="location-select" id="locationDropdown1"
					style="width: 100%;">
					<option value="">Select Location</option>
					<option value="mumbai">Mumbai</option>
					<option value="noida">Noida</option>
					<option value="green-heights">Green Heights</option>
				</select>
			</div>

			<div class="section-header">
				<select class="location-select" id="locationDropdown2"
					style="width: 100%;">
					<option value="">Select Location</option>
					<option value="mumbai">Mumbai</option>
					<option value="noida">Noida</option>
					<option value="green-heights">Green Heights</option>
				</select>
			</div>


		</div>

		<div class="scroll-wrapper">
			<div class="card-container">
				<div class="custom-card">
					<div class="card-image">
						<img src="upload/apartments.jpeg" alt="Card Image">
					</div>
					<div class="card-text">
						<h2>Green Heights</h2>
						<p>
							<i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra,
							India
						</p>
						<div class="property-row">
							<p>
								<i class="fa-solid fa-house"></i> 3 BHK
							</p>
							<p class="price">
								<strong>Rs.3000</strong>
							</p>
						</div>
						<div class="horizontal-line"></div>

						<div class="profile-image-wrapper">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image" />
								<h2>Jane Cooper</h2>
							</div>
						</div>
					</div>
				</div>
				<!-- second card -->
				<div class="custom-card">
					<div class="card-image">
						<img src="upload/apartments.jpeg" alt="Card Image">
					</div>
					<div class="card-text">
						<h2>Green Heights</h2>
						<p>
							<i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra,
							India
						</p>
						<div class="property-row">
							<p>
								<i class="fa-solid fa-house"></i> 3 BHK
							</p>
							<p class="price">
								<strong>Rs.3000</strong>
							</p>
						</div>
						<div class="horizontal-line"></div>

						<div class="profile-image-wrapper">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image" />
								<h2>Jane Cooper</h2>
							</div>
						</div>
					</div>
				</div>

				<!-- third card -->
				<div class="custom-card">
					<div class="card-image">
						<img src="upload/apartments.jpeg" alt="Card Image">
					</div>
					<div class="card-text">
						<h2>Green Heights</h2>
						<p>
							<i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra,
							India
						</p>
						<div class="property-row">
							<p>
								<i class="fa-solid fa-house"></i> 3 BHK
							</p>
							<p class="price">
								<strong>Rs.3000</strong>
							</p>
						</div>
						<div class="horizontal-line"></div>

						<div class="profile-image-wrapper">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image" />
								<h2>Jane Cooper</h2>
							</div>
						</div>
					</div>
				</div>


				<div class="custom-card">
					<div class="card-image">
						<img src="upload/apartments.jpeg" alt="Card Image">
					</div>
					<div class="card-text">
						<h2>Green Heights</h2>
						<p>
							<i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra,
							India
						</p>
						<div class="property-row">
							<p>
								<i class="fa-solid fa-house"></i> 3 BHK
							</p>
							<p class="price">
								<strong>Rs.3000</strong>
							</p>
						</div>
						<div class="horizontal-line"></div>

						<div class="profile-image-wrapper">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image" />
								<h2>Jane Cooper</h2>
							</div>
						</div>
					</div>
				</div>

				<div class="custom-card">
					<div class="card-image">
						<img src="upload/apartments.jpeg" alt="Card Image">
					</div>
					<div class="card-text">
						<h2>Green Heights</h2>
						<p>
							<i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra,
							India
						</p>
						<div class="property-row">
							<p>
								<i class="fa-solid fa-house"></i> 3 BHK
							</p>
							<p class="price">
								<strong>Rs.3000</strong>
							</p>
						</div>
						<div class="horizontal-line"></div>

						<div class="profile-image-wrapper">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image" />
								<h2>Jane Cooper</h2>
							</div>
						</div>
					</div>
				</div>

				<div class="custom-card">
					<div class="card-image">
						<img src="upload/apartments.jpeg" alt="Card Image">
					</div>
					<div class="card-text">
						<h2>Green Heights</h2>
						<p>
							<i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra,
							India
						</p>
						<div class="property-row">
							<p>
								<i class="fa-solid fa-house"></i> 3 BHK
							</p>
							<p class="price">
								<strong>Rs.3000</strong>
							</p>
						</div>
						<div class="horizontal-line"></div>

						<div class="profile-image-wrapper">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image" />
								<h2>Jane Cooper</h2>
							</div>
						</div>
					</div>
				</div>

			</div>


		</div>



	</main>
	<!-- Select2 CSS -->
	<link
		href="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/css/select2.min.css"
		rel="stylesheet" />

	<!-- jQuery (required) -->
	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

	<!-- Select2 JS -->
	<script
		src="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/js/select2.min.js"></script>


	<script src="js/adminscript.js"></script>
	<script>
		$(document).ready(function() {
			$('.location-select').select2({
				placeholder : "Select Location",
				allowClear : true
			});
		});
	</script>


</body>


</html>