<!-- <%@ page language="java" contentType="text/html; charset=ISO-8859-1"
pageEncoding="ISO-8859-1"%> -->
<!DOCTYPE html>
<html>

<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <script src="https://kit.fontawesome.com/ae73087723.js" crossorigin="anonymous"></script>
  <link href="https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css" rel="stylesheet" />
  <script src="https://cdnjs.cloudflare.com/ajax/libs/apexcharts/3.46.0/apexcharts.min.js"></script>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css"
    integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm" crossorigin="anonymous" />
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" />
  <script src="https://code.jquery.com/jquery-3.2.1.slim.min.js"
    integrity="sha384-KJ3o2DKtIkvYIK3UENzmM7KCkRr/rE9/Qpg6aAZGJwFDMVNA/GpGFF93hXpG5KkN"
    crossorigin="anonymous"></script>
  <script src="https://cdn.jsdelivr.net/npm/popper.js@1.12.9/dist/umd/popper.min.js"
    integrity="sha384-ApNbgh9B+Y1QKtv3Rn7W3mgPxhU9K/ScQsAP7hUibX39j7fakFPskvXusvfa0b4Q"
    crossorigin="anonymous"></script>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/js/bootstrap.min.js"
    integrity="sha384-JZR6Spejh4U02d8jOt6vLEHfe/JQGiRRSQQxSfFWpi1MquVdAyjUar5+76PVCmYl"
    crossorigin="anonymous"></script>
  <title>Profile</title>
  <link rel="stylesheet" href="css/admin.css" />
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Jost&display=swap" rel="stylesheet">

</head>


<body>
  <jsp:include page="sideNav.jsp"></jsp:include>
  <jsp:include page="header.jsp"></jsp:include>
  <main id="main" class="main">


    <!-- profile section -->
    <div class="security-card">

      <div class="profile-tabs">

        <button class="tab-button active" onclick="showTab('edit')">Edit Profile</button>
        <button class="tab-button" onclick="showTab('security')">Security</button>
      </div>

      <div id="edit-section" class="profile-section">
        <div class="edit-profile-content">
          <!-- Profile Image -->
          <div class="profile-image-wrapper" id="prof-img">
            <img src="https://i.pravatar.cc/150?img=5" alt="Profile" class="profile-image" />
            <button class="edit-icon">
              <i class="fas fa-pen"></i>
            </button>
          </div>

          <!-- Form beside image -->
          <form>
            <div class="input-fields">
              <div class="input-box">
                <label for="adminName">Full Name</label>
                <input type="text" id="adminName" name="adminName" />
              </div>

              <div class="input-box">
                <label for="adminEmail">Email Address</label>
                <input type="email" id="adminEmail" name="adminEmail" />
              </div>
            </div>

            <!-- Row 2 -->
            <div class="input-fields">
              <div class="input-box">
                <label for="adminMobile">Mobile Number</label>
                <input type="text" id="adminMobile" name="adminMobile" readonly />
              </div>

              <div class="input-box">
                <label for="adminPassword">Password</label>
                <input type="text" id="adminPassword" name="adminPassword" />
              </div>
            </div>

            <!-- Row 3 -->
            <div class="input-fields">
              <div class="input-box">
                <label for="adminIdText">Admin ID</label>
                <input type="text" id="adminIdText" name="adminIdText" readonly />
              </div>
            </div>
          </form>
        </div>
      </div>
      <!-- security -->

      <div id="security-section" class="tab-content" style="display: none;">

        <h2>Two-Factor Authentication</h2>

        <div class="security-toggle">
          <label class="switch">
            <input type="checkbox" />
            <span class="slider round"></span>
          </label>
          <span>Enable or disable two factor authentication</span>
        </div>


        <div class="security-input-group">
          <label>Current Password</label>
          <input type="password" placeholder="************" />
        </div>

        <div class="security-input-group">
          <label>New Password</label>
          <input type="password" placeholder="************" />
        </div>

        <div class="security-btn-wrapper">
          <button class="security-save-btn">Save</button>
        </div>


      </div>


    </div>


    </div>


    </div>
  </main>

  <script src="./profile.js"></script>

  <script>
    $(document).ready(function () {
      $.ajax({
        url: '/PropSarthiProject/api/Admin/AllUser',
        type: 'GET',
        success: function (response) {
          if (response.status && Array.isArray(response.data) && response.data.length > 0) {
            const admin = response.data[0]; // Fetch the first admin

            // Populate fields
            $('#adminName').val(admin.name);
            $('#adminIdText').val(admin.adminId);
            $('#adminEmail').val(admin.email);
            $('#adminMobile').val(admin.mobile);
            $('#adminPassword').val(admin.password);
          }
        },
        error: function (xhr) {
          console.error("Error fetching admin profile:", xhr);
        }
      });
    });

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
</body>

</html>