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
	
<title>Header</title>
<link rel="stylesheet" href="css/admin.css" />
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link href="https://fonts.googleapis.com/css2?family=Jost&display=swap"
	rel="stylesheet">

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" />

</head>
<body>
	<header id="header" class="header fixed-top d-flex align-items-center">
		<div class="header-left d-flex">
			<a href="index" class="logo d-flex align-items-center"> <img
				src="upload/logo-b.png" style="width: 40px; height: 40px;" /> <span
				class="ml-1"
				style="color: #8C57FF; font-weight: 600; font-size: 20px;">PROPSARTHI</span>
			</a> <i class="bi bi-list toggle-sidebar-btn"></i>
		</div>
		<div class="header-right">
			<div class="d-flex align-items-center">
				
				<div class="nav-item dropdown pr-3">
					<a class="nav-link nav-profile d-flex align-items-center pr-0"
						href="#" data-toggle="dropdown">
						<div class="profile-head d-flex" style="gap: 20px; cursor: pointer;">
							<div style="margin-top: 5px; text-align: right;">
								<h4 style="margin-bottom: 0px; font-family: Jost; color: #333;" id="adminId">Admin</h4>
								<p style="margin-bottom: 0px; font-family: Jost; color: #666; font-size: 14px;" id="mobile">Mobile</p>
							</div>
							<div class="profile-head-img">
								<img src="upload/profiledemo.webp" alt="Admin Profile"
									width="60px" height="60px" class="rounded-circle shadow-sm">
							</div>
						</div>
					</a>
					<ul class="dropdown-menu dropdown-menu-right shadow border-0 mt-2" style="border-radius: 10px; min-width: 200px;">
						<li class="dropdown-header text-center py-3">
							<h6 id="adminId2" style="margin-bottom: 0; font-weight: 600; color: #8C57FF;">Admin</h6>
							<span style="font-size: 12px; color: #999;">Administrator</span>
						</li>
						<li><hr class="dropdown-divider"></li>
						<li>
							<a class="dropdown-item d-flex align-items-center py-2" href="profile">
								<i class="bi bi-person mr-2"></i>
								<span>My Profile</span>
							</a>
						</li>
						<li><hr class="dropdown-divider"></li>
						<li>
							<a class="dropdown-item d-flex align-items-center py-2 text-danger" href="logout">
								<i class="bi bi-box-arrow-right mr-2"></i>
								<span>Sign Out</span>
							</a>
						</li>
					</ul>
				</div>
			</div>
		</div>

	</header>

	<script src="js/adminscript.js"></script>
	
	<script>
	$.ajax({
	    url: '/PropSarthiProject/api/Admin/AllUser',
	    type: 'GET',
	    success: function (response) {
	        console.log("full response", response);

	        if (response.status && Array.isArray(response.data) && response.data.length > 0) {
	            let admin = response.data[0]; // take first admin

	            // update HTML
	            $("#adminId").text(admin.adminId);
	            $("#adminId2").text(admin.adminId);
	            $("#mobile").text(admin.mobile);
	        }
	    },
	    error: function (xhr) {
	        console.error("Error fetching admin details:", xhr);
	    }
	});

	// Inactivity Logout (24 Hours)
	let inactivityTimer;
	const logoutTime = 24 * 60 * 60 * 1000; // 24 hours in milliseconds

	function resetTimer() {
	    clearTimeout(inactivityTimer);
	    inactivityTimer = setTimeout(function() {
	        window.location.href = "logout";
	    }, logoutTime);
	}

	// Track activity
	$(document).on('mousemove keypress click scroll', function() {
	    resetTimer();
	});

	// Initial start
	resetTimer();



	</script>
</body>

</html>