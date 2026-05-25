
$(document).ready(function () {
	$.ajax({
		url: "/PropSarthiProject/api/propertieSite/getAllStatesFromPropertySite",
		method: "GET",
		success: function (response) {
			if (response.status && Array.isArray(response.data)) {
				const $dropdown = $('#locationDropdown1');
				$dropdown.empty().append('<option value="">Select State</option>');

				response.data.forEach(function (state) {
					$dropdown.append('<option value="' + state + '">' + state + '</option>');
				});
			} else {
				console.error("Unexpected API format:", response);
			}
		},
		error: function (xhr, status, error) {
			console.error("Failed to fetch states:", error);
		}
	});
});

$(document).ready(function () {
	// On change of state dropdown
	$('#locationDropdown1').change(function () {
		var selectedState = $(this).val();

		if (selectedState !== "") {
			$.ajax({
				url: "/PropSarthiProject/api/propertieSite/getDistrictsByStateFromPropertySite/" + encodeURIComponent(selectedState),
				method: "GET",
				success: function (response) {
					const $districtDropdown = $('#locationDropdown2');
					$districtDropdown.empty().append('<option value="">Select District</option>');

					if (response.status && Array.isArray(response.data)) {
						response.data.forEach(function (district) {
							$districtDropdown.append('<option value="' + district + '">' + district + '</option>');
						});
					} else {
						console.error("Invalid district response:", response);
					}
				},
				error: function (xhr, status, error) {
					console.error("Error fetching districts:", error);
				}
			});
		} else {
			$('#locationDropdown2').empty().append('<option value="">Select District</option>');
		}
	});
});

$(document).ready(function () {
	// Trigger on dropdown change
	$('#locationDropdown1, #locationDropdown2').on('change', function () {
		const state = $('#locationDropdown1').val();
		const district = $('#locationDropdown2').val();
		const isActiveStatus = 'N';

		if (!state || !district) {
			$('table tbody').html('<tr><td colspan="5" class="text-center">Please select both State and District.</td></tr>');
			return;
		}

		const apiUrl = `/PropSarthiProject/api/propertieSite/GetpropertyByStatusStateAndDistrictForDashboard?isActiveStatus=${isActiveStatus}&stateName=${encodeURIComponent(state)}&districtName=${encodeURIComponent(district)}`;

		$.ajax({
			url: apiUrl,
			method: 'GET',
			success: function (response) {
				const properties = response.data.allProperties || response.data.readyToMove || [];
				if (response.status && properties.length > 0) {
					populateTable(properties);
				} else {
					$('table tbody').html('<tr><td colspan="5" class="text-center">No properties found.</td></tr>');
				}
			},
			error: function () {
				$('table tbody').html('<tr><td colspan="5" class="text-danger text-center">Error loading data.</td></tr>');
			}
		});
	});

	function populateTable(properties) {
		let rows = '';
		$.each(properties, function (index, item) {
			rows += `
        <tr>
          <td>${index + 1}</td>
          <td>${item.title || '-'}</td>
          <td>${item.price || '-'}</td>
          <td>${item.area || 'Agent Name'}</td>
          <td>
  <a href="/PropSarthiProject/viewproperty?id=${item.id}" class="btn btn-sm btn-outline-info">View</a>
</td>

        
        </tr > `;
		});
		$('table tbody').html(rows);
	}
});


$(document).ready(function () {
	const urlParams = new URLSearchParams(window.location.search);
	const id = urlParams.get('id');

	if (id) {
		fetchPropertyDetails(id);
	} else {
		$('#property-details').html('<p class="text-danger">No property ID provided in the URL.</p>');
	}

	function fetchPropertyDetails(id) {
		$.ajax({
			url: `/PropSarthiProject/api/propertieSite/GetById/${id}`,
			method: 'GET',
			success: function (response) {
				if (response.status && response.data && response.data.Property) {
					const property = response.data.Property;
					const basePath = "http://103.14.99.198:8082/PropSarthiProject/images";
					renderProperty(basePath, property);
				} else {
					$('#property-details').html('<p class="text-danger">Property not found.</p>');
				}
			},
			error: function () {
				$('#property-details').html('<p class="text-danger">Error fetching property data.</p>');
			}
		});
	}

	function renderProperty(basePath, property) {
		// Basic property details
		$('#layoutValue').text(property.layout || 'N/A');
		$('#ownershipValue').text(property.ownership || 'N/A');
		$('#superBuiltupAreaValue').text(property.builtupArea || 'N/A');
		$('#constructionStatusValue').text(property.constructionStatus || 'N/A');
		$('#waterSourceValue').text(property.waterSource || 'N/A');
		$('#floorValue').text(property.floor || 'N/A');
		$('#ownershipTypeValue').text(property.ownershipType || 'N/A');
		$('#furnishingStatusValue').text(property.furnishingStatus || 'N/A');

		// Property info section
		$('#propertyInfo').html(`
			<h2>${property.title || 'Untitled Property'}</h2>
			<p><strong>Price:</strong> ₹${property.price || 'N/A'}</p>
			<p><strong>Location:</strong> ${property.area || ''}, ${property.districtName || ''}, ${property.stateName || ''}</p>
			<p><strong>Type:</strong> ${property.propertyType || ''}</p>
			<p><strong>BHK Configuration:</strong> ${property.bhkConfiguration || ''}</p>
			<p><strong>Carpet Area:</strong> ${property.carpetArea || ''}</p>
			<p><strong>Description:</strong> ${property.description || ''}</p>
			<p><strong>Nearby Landmark:</strong> ${property.nearbyLandmark || ''}</p>
			<p><strong>Bedrooms:</strong> ${property.noOfBedrooms || ''}</p>
			<p><strong>Bathrooms:</strong> ${property.noOfBathroom || ''}</p>
			<p><strong>Balconies:</strong> ${property.noOfBalconies || ''}</p>
			<p><strong>Parking:</strong> ${property.coveredParking || 0} Covered, ${property.openParking || 0} Open</p>
		`);

		// Amenities
		const amenitiesString = property.amenities || '';
		const featureList = $('.feature-list');
		featureList.empty();
		if (amenitiesString.trim()) {
			const amenitiesArray = amenitiesString.split(',');
			amenitiesArray.forEach(item => {
				const li = `<li><span class="check-icon"></span> ${item.trim()}</li>`;
				featureList.append(li);
			});
		} else {
			featureList.html('<li>No amenities listed</li>');
		}

		// Nearby Landmark section
		const landmarkList = $('.landmark-list');
		landmarkList.empty(); // Clear existing hardcoded list

		const landmarkString = property.nearbyLandmark || '';
		if (landmarkString.trim()) {
			const landmarkArray = landmarkString.split(',');
			landmarkArray.forEach(item => {
				const li = `<li><span class="check-icon"></span> ${item.trim()}</li>`;
				landmarkList.append(li);
			});
		} else {
			landmarkList.html('<li>No nearby landmarks listed</li>');
		}


		const photos = property.photos || [];
		const galleryTrack = $('#galleryTrack2'); // Container div
		galleryTrack.empty(); // Clear existing images

		if (photos.length > 0) {
			const basePath = property.basePath || 'http://103.14.99.198:8082/PropSarthiProject/images';
			console.log("Image Base Path:", basePath); // 🔍 log base path

			photos.forEach(photo => {
				const imgUrl = `${basePath}/${photo}`;
				console.log("Full Image URL:", imgUrl); // 🔍 log each image URL
				const imgElement = `<img src="${imgUrl}" alt="Property Image"
			style="width: 100%; max-width: 250px; margin: 10px;">`;
				galleryTrack.append(imgElement);
			});
		} else {
			galleryTrack.html('<p>No images available.</p>');
		}


	}
});

