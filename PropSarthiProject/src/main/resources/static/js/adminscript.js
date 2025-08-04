const handleToggleSidebar = () => {
	document.body.classList.toggle('toggle-sidebar');
}

document.addEventListener('DOMContentLoaded', () => {
  const toggleSidebarBtn = document.querySelector('.toggle-sidebar-btn');
  if (toggleSidebarBtn) {
    toggleSidebarBtn.addEventListener('click', handleToggleSidebar);
  } else {
    console.warn("No element found with class 'toggle-sidebar-btn'");
  }
});



// view image from image upload

const dropArea = document.getElementById("drop-area");
const inputFile = document.getElementById("input-file");
const imgView = document.getElementById("img-view");
const text = document.getElementById("upload-text");

// inputFile.addEventListener("change", upload);

function uploadImage() {
	let imgLink = URL.createObjectURL(inputFile.files[0]);
	imgView.style.backgroundImage = `url(${imgLink})`
	imgView.textContent = "";
	imgView.style.border = 0;
	imgView.style.display = 'block'
	text.style.display = 'none';
}

dropArea.addEventListener("dragover", function (e) {
	e.preventDefault()
})

dropArea.addEventListener("drop", function (e) {
	e.preventDefault()
	inputFile.files = e.dataTransfer.files;
	uploadImage()
})

function changeImage(newImageSrc, selectedThumbnail) {
	var galleryId = selectedThumbnail.closest('.image-gallery').id;
	var bigImage = document.getElementById(galleryId).querySelector('.big-image img');
	bigImage.src = newImageSrc;

	var thumbnails = document.getElementById(galleryId).querySelectorAll('.thumbnail');
	thumbnails.forEach(function (thumbnail) {
		thumbnail.classList.remove('selected');
	});

	selectedThumbnail.classList.add('selected');
}




// toggle code script
document.addEventListener('DOMContentLoaded', () => {
	const toggles = document.querySelectorAll('.toggle__input');

	toggles.forEach((toggle) => {
		updateToggleColor(toggle);

		// console.log("updated toggle" , toggle)

		toggle.addEventListener('change', () => {
			updateToggleColor(toggle);
			// console.log(${ toggle.dataset.toggleType } is now ${ toggle.checked });
		});
	});

	function updateToggleColor(input) {
		const label = input.nextElementSibling;
		if (input.checked) {
			label.style.backgroundColor = '#28a745';
		} else {
			label.style.backgroundColor = '#ccc';
		}
	}
});



// if you are having multiple dropdown in your page

// document.querySelectorAll('.wrapper').forEach(wrapper => {
// 	const selectBtn = wrapper.querySelector('.select-btn');
// 	const optionsDrop = wrapper.querySelector('.options');
// 	const searchInput = wrapper.querySelector('.dropsearchinp');

// 	const countries = [
// 		"Afghanistan", "Algeria", "Argentina", "Australia", "Austria", "Bangladesh", "Botswana", "Brazil", "Cabo Verde", "Cambodia", "Cameroon", "Canada",
// 		"Chad", "Chile", "China", "Colombia", "Costa Rica", "Croatia", "Czech Republic", "Denmark", "Ecuador", "Egypt", "Fiji", "Finland", "France", "Georgia", "Germany", "Ghana", "Greece", "Hungary", "Iceland",
// 		"India", "Indonesia", "Italy", "Japan", "Jordan", "Kazakhstan", "Kenya", "Malawi", "Malaysia", "Maldives",
// 		"Nepal", "Netherlands", "New Zealand", "Oman", "Pakistan", "Paraguay", "Peru", "Philippines", "Poland", "Portugal", "Qatar",
// 		"Russia", "Saudi Arabia", "South Africa", "South Korea", "Spain", "Sri Lanka", "Switzerland", "Syria", "Thailand",
// 		"Turkey", "Uganda", "Ukraine", "United Arab Emirates", "United Kingdom", "United States of America", "Uruguay", "Venezuela", "Vietnam", "Yemen", "Zambia", "Zimbabwe"
// 	];

// 	// Populate dropdown
// 	function populateOptions(selectedCountry = "") {
// 		optionsDrop.innerHTML = "";
// 		countries.forEach(country => {
// 			const isSelected = country === selectedCountry ? "selected" : "";
// 			const li = `<li onclick="this.closest('.wrapper').__update('${country}')"
//                     class="${isSelected}">${country}</li>`;
// 			optionsDrop.insertAdjacentHTML("beforeend", li);
// 		});
// 	}

// 	// Search filter
// 	searchInput.addEventListener("keyup", () => {
// 		const val = searchInput.value.toLowerCase();
// 		const filtered = countries.filter(c => c.toLowerCase().startsWith(val));
// 		optionsDrop.innerHTML = filtered.length
// 			? filtered.map(c => `<li onclick="this.closest('.wrapper').__update('${c}')">${c}</li>`).join("")
// 			: `<p>Oops! Country not found</p>`;
// 	});

// 	// Toggle dropdown
// 	selectBtn.addEventListener("click", () => {
// 		wrapper.classList.toggle("active");
// 	});

// 	// Add custom method to update selected name
// 	wrapper.__update = function (country) {
// 		searchInput.value = "";
// 		populateOptions(country);
// 		wrapper.classList.remove("active");
// 		selectBtn.querySelector("span").innerText = country;
// 	};

// 	populateOptions();
// });






// if you are having single search dropdown in your entire page use the below code

const wrapper = document.querySelector('.wrapper');
selectBtn = wrapper.querySelector('.select-btn');
optionsdropbtn = wrapper.querySelector(".options");
dropBtnSearchInput = wrapper.querySelector(".dropsearchinp")

const countries = [
	"Afghanistan", "Algeria", "Argentina", "Australia", "Austria", "Bangladesh", "Botswana", "Brazil", "Cabo Verde", "Cambodia", "Cameroon", "Canada",
	"Chad", "Chile", "China", "Colombia", "Costa Rica", "Croatia", "Czech Republic", "Denmark", "Ecuador", "Egypt", "Fiji", "Finland", "France", "Georgia", "Germany", "Ghana", "Greece", "Hungary", "Iceland",
	"India", "Indonesia", "Italy", "Japan", "Jordan", "Kazakhstan", "Kenya", "Malawi", "Malaysia", "Maldives",
	"Nepal", "Netherlands", "New Zealand", "Oman", "Pakistan", "Paraguay", "Peru", "Philippines", "Poland", "Portugal", "Qatar",
	"Russia", "Saudi Arabia", "South Africa", "South Korea", "Spain", "Sri Lanka", "Switzerland", "Syria", "Thailand",
	"Turkey", "Uganda", "Ukraine", "United Arab Emirates", "United Kingdom", "United States of America", "Uruguay", "Venezuela", "Vietnam", "Yemen", "Zambia", "Zimbabwe"
];

function addCountry(selectedopt) {
	optionsdropbtn.innerHTML = ""
	countries.forEach(count => {
		let isSelected = count == selectedopt ? "selected" : ""
		let li = `<li onclick="updateName(this)" class="${isSelected}">${count}</li>`;
		optionsdropbtn.insertAdjacentHTML("beforeend", li)
	})
}
addCountry()

function updateName(selectedLi) {
	dropBtnSearchInput.value = "";
	addCountry(selectedLi.innerText)
	wrapper.classList.remove("active");
	selectBtn.firstElementChild.innerText = selectedLi.innerText
}

dropBtnSearchInput.addEventListener("keyup", ()=>{
	let arr = [];
	let searchVal = dropBtnSearchInput.value.toLowerCase();
	arr = countries.filter(data => {
		return data.toLowerCase().startsWith(searchVal);

	}).map(data =>`<li onclick="updateName(this)">${data}</li>`).join("")
	optionsdropbtn.innerHTML = arr ? arr : `<p>Oops! Country not found</p>`;
})

selectBtn.addEventListener("click", () => {
	wrapper.classList.toggle("active");
})

function showTab(tabName) {
  const buttons = document.querySelectorAll('.tab-button');
  buttons.forEach(btn => btn.classList.remove('active'));

  if (tabName === 'edit') {
    document.querySelector('.tab-button:nth-child(1)').classList.add('active');
    // Show Edit Profile content
  } else if (tabName === 'security') {
    document.querySelector('.tab-button:nth-child(2)').classList.add('active');
    // Show Security content
  }
}
document.addEventListener("DOMContentLoaded", function () {
  const adminId = sessionStorage.getItem("adminId");
  const mobile = sessionStorage.getItem("mobile");

  // Optional: fallback if session is empty
  if (adminId && mobile) {
    document.getElementById("adminName").textContent = adminId;
    document.getElementById("adminRole").textContent = mobile;
  }
});  if (!sessionStorage.getItem("adminId")) {
    window.location.href = "/"; // Update path if needed
  }
