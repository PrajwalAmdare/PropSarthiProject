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
  <title>Admin Dashboard</title>
  <link rel="stylesheet" href="./admin.css" />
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
    <!-- <div class="pagetitle">
      <h1>Dashboard</h1>
      <nav>
        <ol class="breadcrumb">
          <li class="breadcrumb-item">
            <a href="home">
              <i class="bi bi-house-door"></i>
            </a>
          </li>
          <li class="breadcrumb-item action">Dashboard</li>
        </ol>
      </nav>
    </div> -->

    <div class="dashboard mt-3">
      <div class="row">
        <div class="col-lg-12">
          <div class="row">
            <div class="col-xxl-4 col-lg-4">
              <div class="card info-card sales-card">
                <div class="card-body">
                  <h5 class="card-title" style="font-family: Jost;">Congratulations John! 🎉</h5>
                  <p style="font-size: 15px; color: gray; margin: 0;">Best seller of the month</p>

                  <div class="d-flex align-items-center justify-content-between mt-3" style="gap: 0.6rem">
                    <div>
                      <div class="ps-3">
                        <h4 style="color: #8C57FF; font-weight: 600; margin: 0;">$ 42.8k</h4>
                        <p style="font-size: 14px; color: gray;">78% of target 🚀</p>
                      </div>
                      <button class="btn text-white"
                        style="background-color: #7E4EE5; border-radius: 0.25rem; font-size: 13px; font-weight: 600;">View
                        Sales</button>
                    </div>
                    <div>
                      <img src="./trophy.png" alt="Trophy" class="img-fluid"
                        style="object-fit: contain; width: 90px; height: 90px;" />
                    </div>
                  </div>
                </div>
              </div>
            </div>
            <div class="col-xxl-8 col-lg-8">
              <div class="card info-card sales-card">
                <div class="card-body">
                  <h5 class="card-title" style="font-family: Jost;">Property Overview</h5>
                  <p style="font-size: 16px;" class="mt-3">Total <span class="text-success ">48.5% Growth 😎</span> this
                    month</p>
                  <div class="row mt-5">
                    <div class="col-xxl-3 col-lg-3 col-6 col-md-3 d-flex align-items-center" style="gap: 0.6rem;">
                      <div class="smallcards" style="background-color: #7E4EE5;">
                        <img src="./home.png" style="width: 100%; height: 100%; object-fit: cover;" />
                      </div>
                      <div>
                        <p style="font-size: 13px; margin: 0; font-weight: 500;">Total Properties</p>
                        <h6 style="font-size: 20px;" class="mt-1">320</h6>
                      </div>
                    </div>

                    <div class="col-xxl-3 col-lg-3 col-6 col-md-3 d-flex align-items-center" style="gap: 0.6rem;">
                      <div class="smallcards" style="background-color: #56CA00;">
                        <img src="./conversation.png" style="width: 100%; height: 100%; object-fit: cover;" />
                      </div>
                      <div>
                        <p style="font-size: 13px; margin: 0; font-weight: 500;">Total Inquiries</p>
                        <h6 style="font-size: 20px;" class="mt-1">1.2k</h6>
                      </div>
                    </div>

                    <div class="col-xxl-3 col-lg-3 col-6 col-md-3 d-flex align-items-center" style="gap: 0.6rem;">
                      <div class="smallcards" style="background-color: #FFB400;">
                        <img src="./businessman.png" style="width: 100%; height: 100%; object-fit: cover;" />
                      </div>
                      <div>
                        <p style="font-size: 13px; margin: 0; font-weight: 500;">Total Agents</p>
                        <h6 style="font-size: 20px;" class="mt-1">58</h6>
                      </div>
                    </div>

                    <div class="col-xxl-3 col-lg-3 col-6 col-md-3 d-flex align-items-center" style="gap: 0.6rem;">
                      <div class="smallcards" style="background-color: #16B1FF;">
                        <img src="./out-of-stock.png" style="width: 100%; height: 100%; object-fit: cover;" />
                      </div>
                      <div>
                        <p style="font-size: 13px; margin: 0; font-weight: 500;">Sold Out</p>
                        <h6 style="font-size: 20px;" class="mt-1">77</h6>
                      </div>
                    </div>

                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

        <div class="card-container">
          <div class="card1">
            <img src="AdobeStock_581997651_Preview.jpeg" alt="City Image" class="card-image">
          </div>
        <div class="stats-card">
        <div class="card-header">
          <h2 style="font-family: Jost;">Statistics</h2>
          <div class="menu-button" onclick="toggleMenu()">⋮</div>
          <ul class="dropdown-menu" id="menu">
            <li>Weekly</li>
            <li>Monthly</li>
            <li>Yearly</li>
          </ul>
        </div>

        <div class="pie-container">
          <div class="pie-chart" id="chart"></div>
          <div class="center-circle" id="centerText">Properties</div>
        </div>
      </div>
          

        </div>

        <div class="bottom-card">
        <div class="left-section">
          <h3 style="font-family: Jost;">Property Map Location</h3>
            <div class="location">
            <span>Nagpur <span class="light">500</span></span>
            <div class="bar">
              <div class="fill" style="width: 90%;"></div>
            </div>
          </div>

          <div class="location">
            <span>Mumbai <span class="light">320</span></span>
            <div class="bar">
              <div class="fill" style="width: 55%;"></div>
            </div>
          </div>

          <div class="location">
            <span>Pune <span class="light">400</span></span>
            <div class="bar">
              <div class="fill" style="width: 75%;"></div>
            </div>
          </div>

          <div class="location">
            <span>Goa <span class="light">280</span></span>
            <div class="bar">
              <div class="fill" style="width: 35%;"></div>
            </div>
          </div>
          
         

          

          <!-- right section  -->
        </div>
        <div class="right-section">
          <div class="mapbox">
          <img src="OJO4YQ0.jpg" alt="Map" />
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
</script>

</body>

</html>