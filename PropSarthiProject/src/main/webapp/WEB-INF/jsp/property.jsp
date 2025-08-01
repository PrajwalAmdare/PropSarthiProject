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
<link rel="stylesheet" href="css/admin.css" />
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link href="https://fonts.googleapis.com/css2?family=Jost&display=swap"
	rel="stylesheet">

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

						<div class="profile-image-wrapper-sold">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image-sold" />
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

						<div class="profile-image-wrapper-sold">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image-sold" />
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

						<div class="profile-image-wrapper-sold">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image-sold" />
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

						<div class="profile-image-wrapper-sold">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image-sold" />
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

						<div class="profile-image-wrapper-sold">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image-sold" />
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

						<div class="profile-image-wrapper-sold">
							<div class="profile-left">
								<img src="https://i.pravatar.cc/150?img=5" alt="Profile"
									class="profile-image-sold" />
								<h2>Jane Cooper</h2>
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
  chart.style.setProperty('--a', `${angles[0]}deg`);
  chart.style.setProperty('--b', `${angles[1]}deg`);
  chart.style.setProperty('--c', `${angles[2]}deg`);
  chart.style.setProperty('--d', `${angles[3]}deg`);
  chart.style.setProperty('--e', `${angles[4]}deg`);
  chart.style.setProperty('--f', `${angles[5]}deg`);
  chart.style.setProperty('--g', `${angles[6]}deg`);
  chart.style.setProperty('--h', `${angles[7]}deg`);

  const percent = Math.round((values[0] / total) * 100);
  // document.getElementById('centerText').textContent = `${percent}%`;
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

</body>

</html>