
<!DOCTYPE html>
<html lang="en">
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
<title>Property Enquiry</title>
<link rel="stylesheet" href="css/admin.css" />
<link rel="stylesheet" href="css/property.css" />
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link href="https://fonts.googleapis.com/css2?family=Jost&display=swap"
	rel="stylesheet">

</head>
<body class="bg-light">
 <jsp:include page="sideNav.jsp"></jsp:include>
	<jsp:include page="header.jsp"></jsp:include>
<main id="main" class="main">
	<div class="container py-4">
		<div class="card p-3">
			<h5 class="card-title">Property Enquiry</h5>
			<div class="table-responsive">
				<table class="table table-hover align-middle">
					<thead>
						<tr>
							<th style="width: 50px; text-align: center;">Sr No.</th>
							<th style="width: 200px; text-align: center;">Name</th>
							<th style="width: 80px; text-align: center;">Date</th>
							<th style="width: 200px; text-align: center;">Property Name</th>
							<th style="width: 80px; text-align: center;">Price</th>
							<th style="width: 150px; text-align: center;">Agent</th>
							<th style="width: 120px; text-align: center;">Status</th>
							<th style="width: 100px; text-align: center;">Action</th>
						</tr>
					</thead>
					<tbody>

						<tr>
							<td>01</td>
							<td>Mr. Bobby singh rao Verma</td>
							<td>01/09/2020</td>
							<td>Capital height Building</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-success">Successful</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>
						<tr>
							<td>02</td>
							<td>Mr. Bobby</td>
							<td>01/08/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-cancel">Cancelled</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>
						<tr>
							<td>03</td>
							<td>Mr. Bobby</td>
							<td>01/05/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-pending">Pending</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>
						<tr>
							<td>04</td>
							<td>Mr. Bobby</td>
							<td>01/04/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-success">Successful</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>
						<tr>
							<td>05</td>
							<td>Mr. Bobby</td>
							<td>01/08/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-cancel">Cancelled</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>
						<tr>
							<td>06</td>
							<td>Mr. Bobby</td>
							<td>01/02/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-success">Successful</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>
						<tr>
							<td>07</td>
							<td>Mr. Bobby</td>
							<td>01/07/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-pending">Pending</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>
						<tr>
							<td>08</td>
							<td>Mr. Bobby</td>
							<td>01/06/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-success">Successful</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>

						<tr>
							<td>09</td>
							<td>Mr. Bobby</td>
							<td>01/06/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-success">Successful</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>

						<tr>
							<td>10</td>
							<td>Mr. Bobby</td>
							<td>01/06/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-success">Successful</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>

						<tr>
							<td>11</td>
							<td>Mr. Bobby</td>
							<td>01/06/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-success">Successful</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>

						<tr>
							<td>12</td>
							<td>Mr. Bobby</td>
							<td>01/06/2020</td>
							<td>Capital height</td>
							<td>$21.56</td>
							<td>Mr. Joe</td>
							<td><span class="badge badge-success">Successful</span></td>
							<td>
								<div class="action-container">
									<button class="action-btn" onclick="toggleMenu(this)">...</button>
									<div class="dropdown-menu">
										<a href="#">Edit</a> <a href="#">Delete</a>
									</div>
								</div>
							</td>
						</tr>

					</tbody>
				</table>
			</div>
		</div>
	</div>




	</main>
	<script src="./adminscript.js"></script>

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
</script>
	<script>
  function toggleMenu(button) {
    const menu = button.nextElementSibling;
    const isOpen = menu.style.display === 'block';

    document.querySelectorAll('.dropdown-menu').forEach(m => m.style.display = 'none');
    document.querySelectorAll('.action-btn').forEach(b => b.classList.remove('active'));

    if (!isOpen) {
      menu.style.display = 'block';
      button.classList.add('active');
    }
  }

  document.addEventListener('click', function(e) {
    if (!e.target.closest('.action-container')) {
      document.querySelectorAll('.dropdown-menu').forEach(m => m.style.display = 'none');
      document.querySelectorAll('.action-btn').forEach(b => b.classList.remove('active'));
    }
  });
</script>


</body>

</html>