<!-- <%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%> -->
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
	integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM"
	crossorigin="anonymous"></script>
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
<title>All Agents</title>
<link rel="stylesheet" href="css/admin.css" />
</head>


<body style="overflow-y: auto">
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
		<div class="main-content">
			<!-- Add this if your layout has fixed header/sidebar -->
			<div class="container-fluid px-3 pt-3">
				<div class="row justify-content-start g-3">

					<!-- Repeat this block for each card -->
					<div
						class="col-12 col-sm-12 col-md-6 col-xl-4 d-flex justify-content-center">
						<div class="custom-card-agent">
							<div class="left-section">
								<img src="upload/cityview.jpg" alt="Profile" class="profile-img">
							</div>
							<div class="right-section">
								<h5 class="name">Robert Patilson</h5>
								<p class="id">Broker</p>
								<p class="date">Manage Property listings and ensures
									accurate, updated information for clients</p>
								<p style="margin-bottom: 0;">
									Email:&nbsp;<span>premshah23@gmail.com</span>
								</p>
								<p style="margin-bottom: 0;">
									Phone:&nbsp;<span>9532165489</span>
								</p>
								<p style="margin-bottom: 0;">
									Location:&nbsp;<span>Nashik</span>
								</p>
								<button class="btn btn-primary btn-sm open-profile">View
									Profile</button>
							</div>
						</div>
					</div>
					<div
						class="col-12 col-sm-12 col-md-6 col-xl-4 d-flex justify-content-center">
						<div class="custom-card-agent">
							<div class="left-section">
								<img src="upload/cityview.jpg" alt="Profile" class="profile-img">
							</div>
							<div class="right-section">
								<h5 class="name">Robert Patilson</h5>
								<p class="id">Broker</p>
								<p class="date">Manage Property listings and ensures
									accurate, updated information for clients</p>
								<p style="margin-bottom: 0;">
									Email:&nbsp;<span>premshah23@gmail.com</span>
								</p>
								<p style="margin-bottom: 0;">
									Phone:&nbsp;<span>9532165489</span>
								</p>
								<p style="margin-bottom: 0;">
									Location:&nbsp;<span>Nashik</span>
								</p>
								<button class="btn btn-primary btn-sm open-profile">View
									Profile</button>
							</div>
						</div>
					</div>
					<div
						class="col-12 col-sm-12 col-md-6 col-xl-4 d-flex justify-content-center">
						<div class="custom-card-agent">
							<div class="left-section">
								<img src="upload/cityview.jpg" alt="Profile" class="profile-img">
							</div>
							<div class="right-section">
								<h5 class="name">Robert Patilson</h5>
								<p class="id">Broker</p>
								<p class="date">Manage Property listings and ensures
									accurate, updated information for clients</p>
								<p style="margin-bottom: 0;">
									Email:&nbsp;<span>premshah23@gmail.com</span>
								</p>
								<p style="margin-bottom: 0;">
									Phone:&nbsp;<span>9532165489</span>
								</p>
								<p style="margin-bottom: 0;">
									Location:&nbsp;<span>Nashik</span>
								</p>
								<button class="btn btn-primary btn-sm open-profile">View
									Profile</button>
							</div>
						</div>
					</div>
					<div
						class="col-12 col-sm-12 col-md-6 col-xl-4 d-flex justify-content-center">
						<div class="custom-card-agent">
							<div class="left-section">
								<img src="upload/cityview.jpg" alt="Profile" class="profile-img">
							</div>
							<div class="right-section">
								<h5 class="name">Robert Patilson</h5>
								<p class="id">Broker</p>
								<p class="date">Manage Property listings and ensures
									accurate, updated information for clients</p>
								<p style="margin-bottom: 0;">
									Email:&nbsp;<span>premshah23@gmail.com</span>
								</p>
								<p style="margin-bottom: 0;">
									Phone:&nbsp;<span>9532165489</span>
								</p>
								<p style="margin-bottom: 0;">
									Location:&nbsp;<span>Nashik</span>
								</p>
								<button class="btn btn-primary btn-sm open-profile">View
									Profile</button>
							</div>
						</div>
					</div>
					<div
						class="col-12 col-sm-12 col-md-6 col-xl-4 d-flex justify-content-center">
						<div class="custom-card-agent">
							<div class="left-section">
								<img src="upload/cityview.jpg" alt="Profile" class="profile-img">
							</div>
							<div class="right-section">
								<h5 class="name">Robert Patilson</h5>
								<p class="id">Broker</p>
								<p class="date">Manage Property listings and ensures
									accurate, updated information for clients</p>
								<p style="margin-bottom: 0;">
									Email:&nbsp;<span>premshah23@gmail.com</span>
								</p>
								<p style="margin-bottom: 0;">
									Phone:&nbsp;<span>9532165489</span>
								</p>
								<p style="margin-bottom: 0;">
									Location:&nbsp;<span>Nashik</span>
								</p>
								<button class="btn btn-primary btn-sm open-profile">View
									Profile</button>
							</div>
						</div>
					</div>
					<div
						class="col-12 col-sm-12 col-md-6 col-xl-4 d-flex justify-content-center">
						<div class="custom-card-agent">
							<div class="left-section">
								<img src="upload/cityview.jpg" alt="Profile" class="profile-img">
							</div>
							<div class="right-section">
								<h5 class="name">Robert Patilson</h5>
								<p class="id">Broker</p>
								<p class="date">Manage Property listings and ensures
									accurate, updated information for clients</p>
								<p style="margin-bottom: 0;">
									Email:&nbsp;<span>premshah23@gmail.com</span>
								</p>
								<p style="margin-bottom: 0;">
									Phone:&nbsp;<span>9532165489</span>
								</p>
								<p style="margin-bottom: 0;">
									Location:&nbsp;<span>Nashik</span>
								</p>
								<button class="btn btn-primary btn-sm open-profile">View
									Profile</button>
							</div>
						</div>
					</div>
					<div
						class="col-12 col-sm-12 col-md-6 col-xl-4 d-flex justify-content-center">
						<div class="custom-card-agent">
							<div class="left-section">
								<img src="upload/cityview.jpg" alt="Profile" class="profile-img">
							</div>
							<div class="right-section">
								<h5 class="name">Robert Patilson</h5>
								<p class="id">Broker</p>
								<p class="date">Manage Property listings and ensures
									accurate, updated information for clients</p>
								<p style="margin-bottom: 0;">
									Email:&nbsp;<span>premshah23@gmail.com</span>
								</p>
								<p style="margin-bottom: 0;">
									Phone:&nbsp;<span>9532165489</span>
								</p>
								<p style="margin-bottom: 0;">
									Location:&nbsp;<span>Nashik</span>
								</p>
								<button class="btn btn-primary btn-sm open-profile">View
									Profile</button>
							</div>
						</div>
					</div>
					<div
						class="col-12 col-sm-12 col-md-6 col-xl-4 d-flex justify-content-center">
						<div class="custom-card-agent">
							<div class="left-section">
								<img src="upload/cityview.jpg" alt="Profile" class="profile-img">
							</div>
							<div class="right-section">
								<h5 class="name">Robert Patilson</h5>
								<p class="id">Broker</p>
								<p class="date">Manage Property listings and ensures
									accurate, updated information for clients</p>
								<p style="margin-bottom: 0;">
									Email:&nbsp;<span>premshah23@gmail.com</span>
								</p>
								<p style="margin-bottom: 0;">
									Phone:&nbsp;<span>9532165489</span>
								</p>
								<p style="margin-bottom: 0;">
									Location:&nbsp;<span>Nashik</span>
								</p>
								<button class="btn btn-primary btn-sm open-profile">View
									Profile</button>
							</div>
						</div>
					</div>
					<!-- <div class="col-12 col-sm-12 col-md-6 col-xl-4 d-flex justify-content-center">
            <div class="custom-card">
              <div class="left-section"><img src="cityview.jpg" alt="Profile" class="profile-img"></div>
              <div class="right-section">
                <h5 class="name">Robert Patilson</h5>
                <p class="id">#C01234</p>
                <p class="date">Joined: 26 Apr 2020, 12:42 AM</p>
                <button class="btn btn-primary btn-sm open-profile">View Profile</button>
              </div>
            </div>
          </div> -->


					<div class="modal-overlay"></div>

					<!-- Universal Modal container -->
					<div class="custom-modal" id="universalModal">
						<div class="modwrapper" style="margin: 5px;">
							<span class="close-modal">&times;</span>
							<div class="modal-inner-content">
								<!-- Header Section -->
								<div class="user-info-section">
									<div class="user-info-left">
										<div class="user-avatar">
											<img src="upload/profiledemo.webp" alt="">
										</div>
										<h2>John Kipli</h2>
										<p>
											<strong>Email:</strong> example@gmail.com
										</p>
										<p>
											<strong>Phone:</strong> 1238545644
										</p>
										<p>
											<strong>City:</strong> Mumbai
										</p>
										<p>
											<strong>RERA no.:</strong> JKJ35786
										</p>
									</div>

									<div class="user-info-right">
										<h3>Property Status</h3>
										<div class="status-box">
											<div class="status-circle assigned">
												<span>77%</span>
											</div>
											<div>
												<h2>2451</h2>
												<p>Assigned</p>
											</div>
										</div>
										<div class="status-box">
											<div class="status-circle sold">
												<span>90%</span>
											</div>
											<div>
												<h2>1255</h2>
												<p>Solds</p>
											</div>
										</div>
									</div>
								</div>

								<!-- Property Images Section -->
								<div class="property-images-scroll">
									<img src="upload/rowhouses.jpg" alt="Property Image" /> <img
										src="upload/rowhouses.jpg" alt="Property Image" /> <img
										src="upload/rowhouses.jpg" alt="Property Image" /> <img
										src="upload/rowhouses.jpg" alt="Property Image" /> <img
										src="upload/rowhouses.jpg" alt="Property Image" /> <img
										src="upload/rowhouses.jpg" alt="Property Image" /> <img
										src="upload/rowhouses.jpg" alt="Property Image" /> <img
										src="upload/rowhouses.jpg" alt="Property Image" />
									<!-- Add more images here -->
								</div>
							</div>





						</div>
					</div>
				</div>


			</div>
		</div>
		</div>
	</main>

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
	<script src="https://kit.fontawesome.com/a076d05399.js"
		crossorigin="anonymous"></script>
	<script>
    function toggleDropdown() {
      const dropdown = document.getElementById("dropdownMenu");
      dropdown.style.display =
        dropdown.style.display === "flex" ? "none" : "flex";
    }

    // Optional: Click outside to close
    window.addEventListener("click", (e) => {
      const dropdown = document.getElementById("dropdownMenu");
      if (!e.target.closest(".actions")) {
        dropdown.style.display = "none";
      }
    });

    // js for popup modal
    function setupModalTriggers(
        triggerSelector,
        modalSelector,
        closeSelector
      ) {
        // Get all trigger buttons
        const triggers = document.querySelectorAll(triggerSelector);
        const modal = document.querySelector(modalSelector);
        const closeBtn = modal.querySelector(closeSelector);
        const overlay = document.querySelector('.modal-overlay'); // ✅ new overlay

        // Show modal on button click
        triggers.forEach((trigger) => {
          trigger.addEventListener("click", () => {
            modal.style.display = "block"; 
            overlay.classList.add("show");
          });
        });

        // Hide modal on close button click
        if (closeBtn) {
          closeBtn.addEventListener("click", () => {
            modal.style.display = "none";
            overlay.classList.remove("show");
          });
        }

        // Optional: hide modal when clicking outside the modal content
        // window.addEventListener("click", (event) => {
        //   if (event.target === modal) {
        //     modal.style.display = "none";
        //   }
        // });
      }

      setupModalTriggers(".open-profile", ".custom-modal", ".close-modal");
  </script>
</body>

</html>
