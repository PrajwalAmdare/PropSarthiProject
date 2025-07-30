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
  <title>Customer Data</title>
  <link rel="stylesheet" href="./customerdata.css" />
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
            <a href="property.html" style="text-decoration: none;">
              <i class="fa-solid fa-building-circle-check"></i>
              <span style="font-family: 'Jost'">View Properties</span>
            </a>
          </li>
          <li>
            <a href="soldProperties.html">
              <i class="fa-solid fa-building-circle-check"></i>
              <span style="font-family: 'Jost'">Sold Properties</span>
            </a>
          </li>    
    </ul>
    

    <li class="nav-item">
      <a href="agent.html" class="nav-link" style="display: block">
        <i class="fa-solid fa-user-tie"></i>
        <span style="font-family: 'Jost'">Agent</span>
      </a>
    </li>

    <li class="nav-item">
      <a href="customer.html" class="nav-link" style="display: block">
        <i class="fa-solid fa-users"></i>
        <span style="font-family: 'Jost'">Customers</span>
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

<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Recent Payments Queue</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet" />

  <style>
        a {
      text-decoration: none;
    }

    a:hover {
      text-decoration: none;
    }

    .badge-success {
      background-color: #34d16b;
      color: #ffffff;
      padding: 5px 10px;
      border-radius: 6px;
      font-size: 0.8rem;
    }

      .badge-cancel {
      background-color: #f57356;
      color: #ffffff;
      padding: 5px 10px;
      border-radius: 6px;
      font-size: 0.8rem;
    }

     .badge-pending {
      background-color: #ffc042;
      color: #ffffff;
      padding: 5px 10px;
      border-radius: 6px;
      font-size: 0.8rem;
    }
   
   
    .badge-danger {
      background-color: #eff9d5;
      color: #991b1b;
      padding: 5px 10px;
      border-radius: 20px;
      font-size: 0.8rem;
    }

    .badge-warning {
      background-color: #fef3c7;
      color: #92400e;
      padding: 5px 10px;
      border-radius: 20px;
      font-size: 0.8rem;
    }

    .card  {
      border-radius: 15px;
      box-shadow: 0 4px 12px6 rgba(0, 0, 0, 0.05);
      width: 1370px;
  
    }

    .card-title {
      font-weight: 600;
      padding: 10px 0;
    }

    .action-container {
  position: relative;
  display: inline-block;
}

thead th {
  text-align: center;
  vertical-align: middle;
  height: 70px;
}
tbody tr{
    text-align: center;
  vertical-align: middle;

}

.badge {
  display: inline-block;
  width: 70px;  
}       

  </style>
</head>
<body class="bg-light">
<div class="main-content">
 <div class="container py-4">
    <div class="card p-3">
      <h5 class="card-title">Customer Data</h5>
      <div class="table-responsive table-wrapper">
        <table class="table table-hover align-middle mb-0">
           <thead>
            <tr>
              <th style="width: 50px; text-align:center;">Sr No.</th>
              <th style="width: 120px; text-align:center;">Property Name</th>
              <th style="width: 80px; text-align:center;">BHK Size</th>
              <th style="width: 80px; text-align:center;">Location</th>
              <th style="width: 80px; text-align:center;">Agent</th>
              <th style="width: 80px; text-align:center;">Price Range</th>
              <th style="width: 80px; text-align:center;">Status</th>
            </tr>
          </thead>
          <tbody>
             
            <tr style="height: 40px;">
              <td>01</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-cancel">Hot</span></td>              
            </tr>

             <tr>
              <td>02</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-success">cool</span></td>              
            </tr>

             <tr>
              <td>03</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-pending">warm</span></td>                
            </tr>

             <tr>
              <td>04</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-pending">warm</span></td>              
            </tr>

             <tr>
              <td>05</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-pending">warm</span></td>               
            </tr>

             <tr>
              <td>06</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-pending">warm</span></td>               
            </tr>

             <tr>
              <td>07</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
               <td><span class="badge badge-cancel">Hot</span></td>             
            </tr>

             <tr>
              <td>08</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
               <td><span class="badge badge-cancel">Hot</span></td>               
            </tr>

             <tr>
              <td>09</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
               <td><span class="badge badge-cancel">Hot</span></td>              
            </tr>

            <tr>
              <td>10</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-cancel">Hot</span></td>              
            </tr>

            <tr>
              <td>11</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-success">cool</span></td>              
            </tr>

            <tr>
              <td>12</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-success">cool</span></td>             
            </tr>

            <tr>
              <td>13</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-success">cool</span></td>              
            </tr>

            <tr>
              <td>14</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-success">cool</span></td>              
            </tr>

            <tr>
              <td>15</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-success">cool</span></td>             
            </tr>
            
            <tr>
              <td>16</td>
              <td>Linking Heights</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>Mr. Joe</td>
              <td>60-70 lacs</td>
              <td><span class="badge badge-success">cool</span></td>               
            </tr>
             
            
          </tbody>
        </table>
      </div>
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