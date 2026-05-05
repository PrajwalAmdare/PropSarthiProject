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

<title>Leads</title>
<link rel="stylesheet" href="css/admin.css" />
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link href="https://fonts.googleapis.com/css2?family=Jost&display=swap"
	rel="stylesheet">

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" />

<style>
a {
	text-decoration: none;
}

a:hover {
	text-decoration: none;
}

.action-btn {
	background-color: #f3f4f6;
	border: none;
	border-radius: 20%;
	width: 35px;
	height: 35px;
	display: flex;
	align-items: center;
	justify-content: center;
	font-size: 20px;
	color: #6b7280;
}

.card {
	border-radius: 15px;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
	min-width: 1370px;
}

.card-title {
	font-weight: 600;
	padding: 10px 0;
}

.action-container {
	position: relative;
	display: inline-block;
}

.dropdown-menu {
	display: none;
	position: absolute;
	top: 40px;
	right: 0;
	background: #fff;
	border: 1px solid #ccc;
	min-width: 100px;
	border-radius: 5px;
	z-index: 1000;
	box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.dropdown-menu a {
	display: block;
	padding: 8px 12px;
	color: #333;
	text-decoration: none;
	font-size: 14px;
}

.dropdown-menu a:hover {
	background-color: #f0f0f0;
}

.action-btn:hover {
	cursor: pointer
}

.action-btn.active {
	background-color: rgb(108, 219, 108);
	color: white;
}

thead th {
	text-align: center;
	vertical-align: middle;
	height: 70px;
}

tbody tr {
	text-align: center;
	vertical-align: middle;
}
</style>
</head>
<body>
	<jsp:include page="sideNav.jsp"></jsp:include>
	<jsp:include page="header.jsp"></jsp:include>
	<main id="main" class="main">


		<div class="container py-4" style="margin-left: none;">
			<div class="card p-3">
				<h5 class="card-title">Leads</h5>
				<div class="table-responsive">
					<table class="table table-hover align-middle">
						<thead>
							<tr>
								<th style="width: 50px; text-align: center;">Sr No.</th>
								<th style="width: 200px; text-align: center;">Name</th>
								<th style="width: 80px; text-align: center;">Address</th>
								<th style="width: 150px; text-align: center;">Email</th>
								<th style="width: 100px; text-align: center;">Mobile</th>
								<th style="width: 100px; text-align: center;">Property Name</th>
								<th style="width: 100px; text-align: center;">Property
									Address</th>
								<th style="width: 200px; text-align: center;">BHK size</th>
							</tr>
						</thead>
						<tbody >


						</tbody>
					</table>
				</div>
			</div>
		</div>


	</main>
	<!-- Select2 CSS -->


	<!-- jQuery (required) -->
	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

	<!-- Select2 JS -->
	<script
		src="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/js/select2.min.js"></script>


	<script src="js/adminscript.js"></script>
	<script>
	$(document).ready(function () {
	    const cpid = new URLSearchParams(window.location.search).get('cpid');
	    console.log("cpid from URL:", cpid);

	    var contextPath = "/PropSarthiProject";

	    if (!cpid) {
	        alert("No Agent ID provided.");
	        return;
	    }

	    $.ajax({
	        url: contextPath + "/api/Leads/getOwnLeadByAgent",
	        type: "GET",
	        data: { cpId: cpid },
	        dataType: "json",
	        success: function (response) {
	            console.log("API Response:", response);

	            if (!Array.isArray(response) || response.length === 0) {
	                alert("No leads found for this Agent.");
	                return;
	            }
	            let $tbody = $(".table tbody"); 
	            $tbody.empty(); 

	            response.forEach((lead, index) => {
	                let $tr = $("<tr>");

	                $("<td>").text(index + 1).appendTo($tr);
	                $("<td>").text(lead.name || '').appendTo($tr);
	                $("<td>").text(lead.adrs || '').appendTo($tr);
	                $("<td>").text(lead.email || '').appendTo($tr);
	                $("<td>").text(lead.mobile || '').appendTo($tr);
	                $("<td>").text(lead.propertyName || '').appendTo($tr);
	                $("<td>").text(lead.propertyAddress || '').appendTo($tr);
	                $("<td>").text(lead.bhkSize || '').appendTo($tr);

	                $tbody.append($tr);
	            });
	        },
	        error: function (xhr, status, error) {
	            console.error("Error fetching data:", status, error);
	            alert("Error fetching data.");
	        }
	    });
	});

	</script>


</body>


</html>