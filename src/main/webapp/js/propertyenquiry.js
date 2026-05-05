$(document).ready(function() {

	// Load states on page load
	$.ajax({
		url: "/PropSarthiProject/api/AreaAdmin/getAllStatesFromAreaAdmin",
		method: "GET",
		success: function(response) {
			const $stateDropdown = $("#locationDropdown1");
			$stateDropdown.empty().append('<option value="">Select State</option>');
			if (response.status && Array.isArray(response.data)) {
				response.data.forEach(function(state) {
					$stateDropdown.append('<option value="' + state + '">' + state + '</option>');
				});
			}
		},
		error: function() {
			console.error("Failed to load states.");
		}
	});

	// Load districts when a state is selected
	$("#locationDropdown1").on("change", function() {
		const state = $(this).val();
		const $districtDropdown = $("#locationDropdown2");

		$districtDropdown.empty().append('<option value="">Select District</option>');

		if (!state) return;

		$.ajax({
			url: "/PropSarthiProject/api/AreaAdmin/getDistrictsByStateFromAreaAdmin/" + encodeURIComponent(state),
			method: "GET",
			success: function(response) {
				if (response.status && Array.isArray(response.data)) {
					response.data.forEach(function(district) {
						$districtDropdown.append('<option value="' + district + '">' + district + '</option>');
					});
				}
			},
			error: function() {
				console.error("Failed to load districts.");
			}
		});
	});

	// Fetch inquiries when district changes
	$("#locationDropdown2").on("change", function() {
		const state = $("#locationDropdown1").val();
		const district = $(this).val();

		if (!state || !district) return;

		fetchInquiries(state, district);
	});

	// Function to fetch inquiries
	function fetchInquiries(state, district) {
		$.ajax({
			url: `/PropSarthiProject/api/Customer/getInquiriesByStateDistrict/${encodeURIComponent(state)}/${encodeURIComponent(district)}?leadFlag=true`,
			method: "GET",
			success: function(response) {
				console.log("Inquiries API Response:", response);
				const $tbody = $("table tbody");
				$tbody.empty();

				if (response.status && Array.isArray(response.data) && response.data.length > 0) {
					response.data.forEach(function(item, index) {
						const property = item.property || {};
						$tbody.append(`
                            <tr>
                                <td>${index + 1}</td>
                                <td>${property.title || '--'}</td>
                                <td>${property.price || '--'}</td>
                                <td>${property.area || '--'}</td>
                                 <td>
<a href="/PropSarthiProject/viewenquiry?areaAdminId=${property.areaAdminAmId}" class="btn btn-sm btn-outline-info">View</a>
</td>
                            </tr>
                        `);
					});
				} else {
					$tbody.append('<tr><td colspan="5" class="text-center text-muted">No inquiries found</td></tr>');
				}
			},
			error: function(xhr) {
				console.error("Error fetching inquiries:", xhr);
			}
		});
	}

	// Example click event for view button
	$(document).on("click", ".view-btn", function() {
		const id = $(this).data("id");
		alert("View details for Inquiry ID: " + id);
		// You can redirect or open modal here
	});

});
