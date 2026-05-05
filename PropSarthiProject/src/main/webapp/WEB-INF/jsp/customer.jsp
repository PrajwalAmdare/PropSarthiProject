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
<title>Our Customers</title>
<link rel="stylesheet" href="css/admin.css" />

</head>

<body style="overflow-y: auto" class="dimmed">
	<jsp:include page="sideNav.jsp"></jsp:include>
	<jsp:include page="header.jsp"></jsp:include>
	<main id="main" class="main">
		<div class="main-content">

			<div class="container py-4" style="margin-left: none;">
    <div class="card p-3">
      <h5 class="card-title">Customer Enquiry</h5>
      <div class="table-responsive">
        <table class="table table-hover align-middle">
           <thead>
            <tr>
              <th style="width: 50px; text-align:center;">Sr No.</th>
              <th style="width: 200px; text-align:center;">Customer ID</th>
              <th style="width: 80px; text-align:center;">Customer Name</th>
              <th style="width: 150px; text-align:center;">Address</th>
              <th style="width: 100px; text-align:center;">Mobile No</th>
              
            </tr>
          </thead>
          <tbody>
             
           
            
          </tbody>
        </table>
      </div>
    </div>
  </div>
			
		</div>
	</main>

	

	<script src="js/adminscript.js"></script>
	<script src="js/customer.js"></script>
	
	<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
	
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