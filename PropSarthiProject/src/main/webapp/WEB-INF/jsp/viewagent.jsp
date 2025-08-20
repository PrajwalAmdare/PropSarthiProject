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


/* Main section */
main {
	margin-top: 10px;
	padding: 20px;
	margin-left:250px;
}

.property-container1 {
	display: flex;
	width: 100%;
}

.property-card1 {
	width: 100%;
	margin-left: 10px;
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
	margin-left: 10px;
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
		<input type="hidden" id="cpid" name="cpid">
		<h2 class="section-heading1">Customer Overview</h2>
		<div class="property-container1">
			<div class="property-card1">
				<div class="image-wrapper">
					<img
						src="https://images.unsplash.com/photo-1600585154340-be6161a56a0c"
						alt="Property Image">
				</div>
				<div class="customer-card">
					<img id="profileImage" src="default-profile.png"
						alt="Profile Picture" class="profile-img" />


					<div class="customer-details">
						<div id="customerName" class="customername">--</div>
						<p id="customerState" class="customerstate">--</p>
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
					<div class="info-box">
						<label>Status</label> <span id="customerStatus" class="status">--</span>
					</div>
				</div>


			</div>
		</div>

		<!-- card -->
		<div class="card-container">
			<div class="lead-card hot-lead">
				<h3 id="HotCount"></h3>
				<p>Hot Lead</p>
			</div>
			<div class="lead-card warm-lead">
				<h3 id="WarmCount"></h3>
				<p>Warm Lead</p>
			</div>
			<div class="lead-card cold-lead">
				<h3 id="ColdCount"></h3>
				<p>Cold Lead</p>
			</div>
			<div class="lead-card1">
				<h3 id="Totallead"></h3>
				<p>Total Lead</p>
			</div>
		</div>

		<div class="card-container">
			<div class="total-deal-card">Total Deal Closed = 
				<span id="Dealclose"> </span> Units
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

	<!-- Select2 JS -->
	<script>
	$(document).ready(function () {
	    const urlParams = new URLSearchParams(window.location.search);
	    const cpid = urlParams.get('cpid');

	    if (!cpid) {
	        alert("No Agent ID provided.");
	        return;
	    }

	    $.ajax({
	        url: "/PropSarthiProject/api/AgentUser/GetBycpId/" + encodeURIComponent(cpid),
	        method: "GET",
	        success: function (response) {
	            console.log("Full API Response:", response);

	            if (response.status && response.data && response.data.data) {
	                const agent = response.data.data;

	                
	                const imageBasePath = "http://103.14.99.198:8082/PropSarthiProject/images";

	                console.log("📷 Agent photo from API:", agent.photo);

	                if (agent.photo && agent.photo.trim() !== "") {
	                    const imgUrl = imageBasePath + "/" + agent.photo;
	                    console.log("✅ Final Image URL:", imgUrl);

	                    $("#profileImage")
	                        .attr("src", imgUrl)
	                        .off("error")
	                        .on("error", function () {
	                            console.warn("⚠ Image not found, loading default.");
	                            $(this)
	                                .off("error")
	                                .attr("src", "/PropSarthiProject/resources/images/default-profile.png");
	                        });
	                } else {
	                    console.warn("⚠ No photo in API, using default.");
	                    $("#profileImage").attr("src", "/PropSarthiProject/resources/images/default-profile.png");
	                }

	                
	                $("#customerName").text(agent.name || "--");
	                $("#customerState").text(agent.stateName || "--");
	                $("#customerEmail").text(agent.email || "--");
	                $("#customerPhone").text(agent.mobile || "--");

	                let locationText = agent.area || "";
	                if (agent.subArea) {
	                    locationText += (locationText ? ", " : "") + agent.subArea;
	                }
	                $("#customerLocation").text(locationText || "--");
	                $("#customerStatus").text(agent.isActive === "Y" ? "Available" : "Inactive");
	                loadAllLeadCounts();
	              
	               
	            } else {
	                alert("Agent not found.");
	            }
	        },
	        error: function (xhr) {
	            console.error("❌ Error fetching agent data:", xhr);
	            alert("Error fetching data.");
	        }
	    });
	});
	
	function fetchLeadCount(status, targetId) {
		
	    const cpId = new URLSearchParams(window.location.search).get('cpid');

	    if (!cpId) {
	        console.error("❌ No Agent ID provided in URL");
	        return;
	    }

	    $.ajax({
	        url: "api/Leads/countByAgentAndStatus",
	        type: "GET",
	        data: { cpId: cpId, status: status },
	        success: function (response) {
	            console.log(status + " Lead Count:", response);

	            $("#" + targetId).text(response.data.count);
	            TotalLeads();
	        },
	        error: function (xhr, status, error) {
	            console.error("❌ Error fetching " + status + " lead count:", error);
	        }
	    });
	}

	// Fetch Hot, Cold, Warm leads
	function loadAllLeadCounts() {
	    fetchLeadCount("Hot", "HotCount");
	    fetchLeadCount("Cold", "ColdCount");
	    fetchLeadCount("Warm", "WarmCount");
	    fetchLeadCount("Complete", "Dealclose");
	}

	// Calculate total leads
	function TotalLeads() {
	    var hot  = parseInt($("#HotCount").text(), 10) || 0;
	    var cold = parseInt($("#ColdCount").text(), 10) || 0;
	    var warm = parseInt($("#WarmCount").text(), 10) || 0;
	    

	    var total = hot + cold + warm;

	    $("#Totallead").text(total);
	    console.log("🔥 Total Leads:", total);
	}

</script>
	<script src="js/adminscript.js"></script>
</body>

</html>