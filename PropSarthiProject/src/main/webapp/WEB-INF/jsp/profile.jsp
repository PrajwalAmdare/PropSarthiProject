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
  <link rel="stylesheet" href="./profile.css" />
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link href="https://fonts.googleapis.com/css2?family=Jost&display=swap" rel="stylesheet">

</head>


<body>
  <aside id="sidebar" class="sidebar">

    <ul class="sidebar-nav" id="sidebar-nav">
      <li class="nav-item">
        <a href="index.html" class="nav-link" style="display: block">
          <i class="fa-solid fa-house"></i>
          <span style="font-family: 'Jost', sans-serif">Dashboards</span>
        </a>
      </li>

      <li class="nav-item">
        <a class="nav-link collapsed" href="#components-nav" data-toggle="collapse">
          <div class="d-flex" style="gap: 11px;">
            <i class="fa-solid fa-building-columns"></i>
            <span style="font-family: 'Jost', sans-serif">Properties</span>
          </div>
          <i class="fa-solid fa-caret-down"></i>
        </a>

        <ul id="components-nav" class="nav-content collapse" style="list-style-type: none;">
          <li>
            <a href="property.html">
              <i class="fa-solid fa-building-circle-check"></i>
              <span style="font-family: 'Jost'">View Properties</span>
            </a>
          </li>
          <li>
            <a href="soldProperties.html">
              <i class="fa-solid fa-building-circle-check"></i>
              <span style="font-family: 'Jost', sans-serif">Sold Properties</span>
            </a>
          </li>  
    </ul>

    <li class="nav-item">
      <a href="agent.html" class="nav-link" style="display: block">
        <i class="fa-solid fa-user-tie"></i>
        <span style="font-family: 'Jost', sans-serif">Agent</span>
      </a>
    </li>

    <li class="nav-item">
      <a href="customer.html" class="nav-link" style="display: block">
        <i class="fa-solid fa-users"></i>
        <span style="font-family: 'Jost', sans-serif">Customers</span>
      </a>
    </li>

    <li class="nav-item">
      <a href="profile.html" class="nav-link" style="display: block">
        <i class="fa-solid fa-circle-user"></i>
        <span style="font-family: 'Jost', sans-serif">Profile</span>
      </a>
    </li>
  </aside>
  <header id="header" class="header fixed-top d-flex align-items-center">
    <div class="header-left d-flex">
      <a href="/" class="logo d-flex align-items-center">
        <img src="./logo-b.png" style="width: 40px; height: 40px;" />
        <span class="ml-1" style="color: #8C57FF; font-weight: 600; font-size: 20px;">MATERIO</span>
      </a>
      <i class="bi bi-list toggle-sidebar-btn"></i>
    </div>
    <div class="header-right">
      <div class="d-flex align-items-center">
        <i class="fa-solid fa-bell toggle-sidebar-btn"></i>
        <div class="profile-head d-flex" style="gap:20px">
          <div style="margin-top: 5px;">
          <h4 style="margin-bottom: 0px;font-family: Jost;">John Doe</h4>
          <p style="margin-bottom: 0px;font-family: Jost;">Admin</p>
        </div>
        <div class="profile-head-img">
          <img src="profiledemo.webp" alt="" width="60px" height="60px">
        </div>
        </div>
      </div>
    </div>
  </header>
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
    <div class="profile-image-wrapper">
      <img src="https://i.pravatar.cc/150?img=5" alt="Profile" class="profile-image" />
      <button class="edit-icon">
        <i class="fas fa-pen"></i>
      </button>
    </div>

    <!-- Form beside image -->
    <form>
      <div class="input-fields">
        <div class="input-box">
          <label for="firstName">Your Name</label>
          <input type="text" id="firstName" name="firstName" />
        </div>

        <div class="input-box">
          <label for="lastName">User Name</label>
          <input type="text" id="lastName" name="lastName"  />
        </div>
      </div>
       
    <!-- Row 2 -->
     <div class="input-fields">
    <div class="input-box">
      <label for="city">Email</label>
      <input type="email" id="city" name="city"  />
    </div>

    <div class="input-box">
      <label for="pincode">Password</label>
      <input type="text" id="pincode" name="pincode"  />
    </div>
  </div>

  <!-- Row 3 -->
   <div class="input-fields">
    <div class="input-box">
      <label for="city">Date of Birth</label>
      <input type="date" id="city" name="city"  />
    </div>

    <div class="input-box">
      <label for="pincode">Present Address</label>
      <input type="text" id="pincode" name="pincode"  />
    </div>
  </div>

  <!-- Row 4 -->
   <div class="input-fields">
    <div class="input-box">
      <label for="city">Permanent Address</label>
      <input type="text" id="city" name="city"  />
    </div>

    <div class="input-box">
      <label for="pincode">City</label>
      <input type="text" id="pincode" name="pincode"  />
    </div>
  </div>
  <!-- Row 5 -->
   <div class="input-fields">
    <div class="input-box">
      <label for="city">Postal Code</label>
      <input type="text" id="city" name="city"  />
    </div>

    <div class="input-box">
      <label for="pincode">Country</label>
      <input type="number" id="pincode" name="pincode"  />
    </div>
  </div>
  <div class="save-button-wrapper">
  <button type="submit" class="save-button">Save</button>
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