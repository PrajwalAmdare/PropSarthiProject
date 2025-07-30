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
  <title>Properties</title>
  <link rel="stylesheet" href="property.css" />
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link href="https://fonts.googleapis.com/css2?family=Jost&display=swap" rel="stylesheet">

</head>


<body>
  <aside id="sidebar" class="sidebar">

    <ul class="sidebar-nav" id="sidebar-nav">
      <li class="nav-item">
        <a href="index.html" class="nav-link" style="display: block">
          <i class="fa-solid fa-house"></i>
          <span style="font-family: 'Jost', sans-serif;">Dashboards</span>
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
        <div class="card-container">
          <div class="card1">
            <img src="AdobeStock_581997651_Preview.jpeg" alt="City Image" class="card-image">
          </div>
        <div class="stats-card">
          <div class="builder-card">
            <div class="profile-section">
              <div class="avatar-glow">
                <img src="profiledemo.webp" alt="Profile Avatar" />
              </div>
              <div class="builder-info">
                <h2>Joe Rogan</h2>
                <span class="role-badge">Premium Builder</span>
              </div>
            </div>
          
            <div class="stats-section">
              <div class="stat-box">
                <h3>320</h3>
                <p>Total Properties</p>
              </div>
              <div class="progress-ring-container">
                <svg width="100" height="100" class="ring-anim">
                  <circle r="45" cx="50" cy="50" class="track" />
                  <circle r="45" cx="50" cy="50" class="progress" />
                  <text x="50" y="56" class="percent-text">90%</text>
                </svg>
                <p>Activity Score</p>
              </div>
            </div>
          
            <div class="action-row">
              <p>“We don’t just construct buildings — we craft experiences that redefine modern living, one project at a time.”</p>
            </div>
          </div>
          
    </div>
  </div>

        <!-- <div class="bottom-card">
          <div class="table-wrapper">
            <table>
              <thead>
                <div class="table-header">
              <tr>
                <th>Sr no.</th>
                <th>Property Name</th>
                <th>Date</th>
                <th>Price Range</th>
                <th>Status</th>
                <th>Locaton</th>
                <th>BHK size</th>
                <th>Action</th>
              </tr>
              </div>
            </thead>
            <tbody>
            <tr>
              <td>1.</td>
              <td>Ashirwad Apartments</td>
              <td>2025-07-10</td>
              <td>60-90 lacs</td>
              <td>Assigned</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td><div class="icon-box">
                <i class="fa-regular fa-pen-to-square"></i>
                <i class="fa-solid fa-trash"></i>
              </div></td>
            </tr>
            <tr>
              <td>2.</td>
              <td>Ashirwad Apartments</td>
              <td>2025-07-10</td>
              <td>60-90 lacs</td>
              <td>Assigned</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>
                <div class="icon-box">
                  <i class="fa-regular fa-pen-to-square"></i>
                  <i class="fa-solid fa-trash"></i>
                </div>
              </td>
            </tr>
            <tr>
              <td>3.</td>
              <td>Ashirwad Apartments</td>
              <td>2025-07-10</td>
              <td>60-90 lacs</td>
              <td>Assgined</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>
                <div class="icon-box">
                  <i class="fa-regular fa-pen-to-square"></i>
                  <i class="fa-solid fa-trash"></i>
                </div>
              </td>
            </tr>
            <tr>
              <td>4.</td>
              <td>Ashirwad Apartments</td>
              <td>2025-07-10</td>
              <td>60-90 lacs</td>
              <td>Not Assigned</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>
                <div class="icon-box">
                <i class="fa-regular fa-pen-to-square"></i>
                <i class="fa-solid fa-trash"></i>
              </div>
              </td>
            </tr>
            <tr>
              <td>5.</td>
              <td>Ashirwad Apartments</td>
              <td>2025-07-10</td>
              <td>60-90 lacs</td>
              <td>Assigned</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>
                <div class="icon-box">
                <i class="fa-regular fa-pen-to-square"></i>
                <i class="fa-solid fa-trash"></i>
              </div>
              </td>
            </tr>
            <tr>
              <td>6.</td>
              <td>Ashirwad Apartments</td>
              <td>2025-07-10</td>
              <td>60-90 lacs</td>
              <td>Assigned</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>
                <div class="icon-box">
                <i class="fa-regular fa-pen-to-square"></i>
                <i class="fa-solid fa-trash"></i>
              </div>
              </td>
            </tr>
            <tr>
              <td>7.</td>
              <td>Ashirwad Apartments</td>
              <td>2025-07-10</td>
              <td>60-90 lacs</td>
              <td>Assigned</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>
                <div class="icon-box">
                <i class="fa-regular fa-pen-to-square"></i>
                <i class="fa-solid fa-trash"></i>
              </div>
              </td>
            </tr>
            <tr>
              <td>8.</td>
              <td>Ashirwad Apartments</td>
              <td>2025-07-10</td>
              <td>60-90 lacs</td>
              <td>Assigned</td>
              <td>3 BHK</td>
              <td>Mumbai</td>
              <td>
                <div class="icon-box">
                <i class="fa-regular fa-pen-to-square"></i>
                <i class="fa-solid fa-trash"></i>
              </div>
              </td>
            </tr>
            
            </tbody>
            </table>
          </div>
        </div> -->

        <div class="main-container">
          <div class="section-header">
              <select class="location-select">
              <option value="">Select Location</option>
              <option value="mumbai">Mumbai</option>
              <option value="noida">Noida</option>
              <option value="green-heights">Green Heights</option>
              </select>
          </div>
          <div class="section-header">
            <select class="location-select">
            <option value="">Property Type</option>
            <option value="Flat">Flat</option>
            <option value="Duplex">Duplex</option>
            <option value="Villa">Villa</option>
            </select>
        </div>
        <div class="price-range-container">
          <label>Price Range</label>
          <div class="slider-wrapper">
            <input type="range" id="minRange" min="0" max="100" value="30" step="0.1">
            <input type="range" id="maxRange" min="0" max="100" value="70" step="0.1">
            <div class="slider-track"></div>
          </div>
          <div class="price-values">
            <span id="minValue">30.00</span> - <span id="maxValue">70.00</span>
          </div>
        </div>
        
        
          </div>
  
           <div class="scroll-wrapper">
              <div class="card-container">
              <div class="custom-card">
          <div class="card-image">
              <img src="apartments.jpeg" alt="Card Image">
          </div>
          <div class="card-text">
             <div class="card-text-head">
              <h2>Green Heights</h2>
              <p>&#8377; 48.23 Lacs</p>
            </div>
              <p><i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra, India</p>
              <div class="property-row">
              <p><i class="fa-solid fa-house"></i> 3 BHK</p>
              <p class="price"><strong>&#x23CD; 1800 sqft</strong></p>
              <p></p>
              </div>
               <div class="button-box">
                <button><a href="propertyInquiries.html">View Details</a></button>
               </div>
              </div>
          </div>
  <!-- second card -->
          <div class="custom-card">
            <div class="card-image">
              <img src="apartments.jpeg" alt="Card Image">
          </div>
          <div class="card-text">
             <div class="card-text-head">
              <h2>Green Heights</h2>
              <p>&#8377; 48.23 Lacs</p>
            </div>
              <p><i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra, India</p>
              <div class="property-row">
              <p><i class="fa-solid fa-house"></i> 3 BHK</p>
              <p class="price"><strong>&#x23CD; 1800 sqft</strong></p>
              <p></p>
              </div>
               <div class="button-box">
                <button><a href="propertyInquiries.html">View Details</a></button>
               </div>
              </div>
          </div>
  
  <!-- third card -->
          <div class="custom-card">
            <div class="card-image">
              <img src="apartments.jpeg" alt="Card Image">
          </div>
          <div class="card-text">
             <div class="card-text-head">
              <h2>Green Heights</h2>
              <p>&#8377; 48.23 Lacs</p>
            </div>
              <p><i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra, India</p>
              <div class="property-row">
              <p><i class="fa-solid fa-house"></i> 3 BHK</p>
              <p class="price"><strong>&#x23CD; 1800 sqft</strong></p>
              <p></p>
              </div>
               <div class="button-box">
                <button><a href="propertyInquiries.html">View Details</a></button>
               </div>
              </div>
          </div>
  
  
           <div class="custom-card">
            <div class="card-image">
              <img src="apartments.jpeg" alt="Card Image">
          </div>
          <div class="card-text">
             <div class="card-text-head">
              <h2>Green Heights</h2>
              <p>&#8377; 48.23 Lacs</p>
            </div>
              <p><i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra, India</p>
              <div class="property-row">
              <p><i class="fa-solid fa-house"></i> 3 BHK</p>
              <p class="price"><strong>&#x23CD; 1800 sqft</strong></p>
              <p></p>
              </div>
               <div class="button-box">
                <button><a href="propertyInquiries.html">View Details</a></button>
               </div>
              </div>
          </div>
  
          <div class="custom-card">
            <div class="card-image">
              <img src="apartments.jpeg" alt="Card Image">
          </div>
          <div class="card-text">
             <div class="card-text-head">
              <h2>Green Heights</h2>
              <p>&#8377; 48.23 Lacs</p>
            </div>
              <p><i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra, India</p>
              <div class="property-row">
              <p><i class="fa-solid fa-house"></i> 3 BHK</p>
              <p class="price"><strong>&#x23CD; 1800 sqft</strong></p>
              <p></p>
              </div>
               <div class="button-box">
                <button><a href="propertyInquiries.html">View Details</a></button>
               </div>
              </div>
            </div>
  
            <div class="custom-card">
              <div class="card-image">
                <img src="apartments.jpeg" alt="Card Image">
            </div>
            <div class="card-text">
               <div class="card-text-head">
                <h2>Green Heights</h2>
                <p>&#8377; 48.23 Lacs</p>
              </div>
                <p><i class="fa-solid fa-location-dot"></i> Nagpur, Maharashtra, India</p>
                <div class="property-row">
                <p><i class="fa-solid fa-house"></i> 3 BHK</p>
                <p class="price"><strong>&#x23CD; 1800 sqft</strong></p>
                <p></p>
                </div>
                 <div class="button-box">
                  <button><a href="propertyInquiries.html">View Details</a></button>
                 </div>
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