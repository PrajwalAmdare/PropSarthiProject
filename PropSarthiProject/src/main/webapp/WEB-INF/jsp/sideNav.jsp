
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
	<aside id="sidebar" class="sidebar">

		<ul class="sidebar-nav" id="sidebar-nav">
			<li class="nav-item"><a href="index" class="nav-link"
				style="display: block"> <i class="fa-solid fa-house"></i> <span
					style="font-family: 'Jost', sans-serif">Dashboards</span>
			</a></li>

			<li class="nav-item"><a class="nav-link collapsed"
				href="#components-nav" data-toggle="collapse">
					<div class="d-flex" style="gap: 11px;">
						<i class="fa-solid fa-building-columns"></i> <span
							style="font-family: 'Jost', sans-serif">Properties</span>
					</div> <i class="fa-solid fa-caret-down"></i>
			</a>

				<ul id="components-nav" class="nav-content collapse"
					style="list-style-type: none;">
					<li><a href="property"> <i
							class="fa-solid fa-building-circle-check"></i> <span
							style="font-family: 'Jost'">View Properties</span>
					</a></li>
					<li><a href="soldProperties"> <i
							class="fa-solid fa-building-circle-check"></i> <span
							style="font-family: 'Jost', sans-serif">Sold Properties</span>
					</a></li>
				</ul>
			<li class="nav-item"><a class="nav-link collapsed"
				href="#area-master-nav" data-toggle="collapse">
					<div class="d-flex" style="gap: 11px;">
						<i class="fa-solid fa-map-location-dot"></i> <span
							style="font-family: 'Jost', sans-serif">Area Master</span>
					</div> <i class="fa-solid fa-caret-down"></i>
			</a>

				<ul id="area-master-nav" class="nav-content collapse"
					style="list-style-type: none;">
					<li><a href="pendingAreaMaster"> <i class="fa-solid fa-plus"></i> <span
							style="font-family: 'Jost'">Approval Pending Area Master</span>
					</a></li>
					<li><a href="propSarthiAreaMaster"> <i class="fa-solid fa-map-pin"></i>
							<span style="font-family: 'Jost'">PropSarthi Area Master</span>
					</a></li>
				</ul></li>

			<li class="nav-item"><a href="agent" class="nav-link"
				style="display: block"> <i class="fa-solid fa-user-tie"></i> <span
					style="font-family: 'Jost', sans-serif">Channel Partner</span>
			</a></li>

			<li class="nav-item"><a href="customer" class="nav-link"
				style="display: block"> <i class="fa-solid fa-users"></i> <span
					style="font-family: 'Jost', sans-serif">Customers</span>
			</a></li>

			<li class="nav-item"><a href="propertyInquiries"
				class="nav-link" style="display: block"> <i
					class="fa-solid fa-circle-user"></i> <span
					style="font-family: 'Jost', sans-serif">Inquiry</span>
			</a></li>

			 <li class="nav-item"><a href="advertisement" class="nav-link"
				style="display: block"> <i class="fa fa-picture-o"></i>
					<span style="font-family: 'Jost', sans-serif">Promotion Banner</span>
			</a></li> 
	</aside>
	<script src="js/adminscript.js"></script>
</body>

</html>