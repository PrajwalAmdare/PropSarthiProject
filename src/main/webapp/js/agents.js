$(document).ready(function() {
	
	/*$.ajax({
				url: "/api/Leads/getOwnLeadByAgent",
				method: 'GET',
				success: function(response) {
					if (response.status && response.data && response.data.length > 0) {
						$.each(agents, function(index, agent) {
									rows += `
						            <tr>
						                <td class="text-center align-middle">${index + 1}</td>
						                <td class="text-center align-middle">${agent.name || '-'}</td>
						                <td class="text-center align-middle">${agent.adres || '-'}</td>
						                <td class="text-center align-middle">${agent.email || '-'}</td>
						                <td class="text-center align-middle">${agent.mobile || '-'}</td>
										<td class="text-center align-middle">${agent.propertyName || '-'}</td>
										<td class="text-center align-middle">${agent.propertyAddress || '-'}</td>
										<td class="text-center align-middle">${agent.bhkSize || '-'}</td>
						            </tr>
						        `;
								});
								$('table tbody').html(rows);
							}
					 else {
						$('table tbody').html('<tr><td colspan="6" class="text-center text-warning">No active agents found for selected location.</td></tr>');
					}
				
				},
				error: function() {
								$('table tbody').html('<tr><td colspan="6" class="text-center text-danger">Error loading agent data.</td></tr>');
							}
			});*/
	// Load states on page load
	$.ajax({
		url: "/PropSarthiProject/api/propertieSite/states",
		method: "GET",
		success: function(response) {
			const $stateDropdown = $("#locationDropdown1");
			$stateDropdown.empty().append('<option value="">Select State</option>');
			if (response.status && Array.isArray(response.data)) {
				response.data.forEach(function(state) {
					$stateDropdown.append(`<option value="${state.stateName}" data-id="${state.stateId}">${state.stateName}</option>`);
				});
			}
		},
		error: function() {
			console.error("Failed to load states.");
		}
	});

	// Load districts when a state is selected
	$("#locationDropdown1").on("change", function() {
		const stateId = $(this).find(':selected').data('id');
		const $districtDropdown = $("#locationDropdown2");

		$districtDropdown.empty().append('<option value="">Select District</option>');

		if (!stateId) return;

		$.ajax({
			url: `/PropSarthiProject/api/propertieSite/districts/${stateId}`,
			method: "GET",
			success: function(response) {
				if (response.status && Array.isArray(response.data)) {
					response.data.forEach(function(district) {
						$districtDropdown.append(`<option value="${district.districtName}">${district.districtName}</option>`);
					});
				}
			},
			error: function() {
				console.error("Failed to load districts.");
			}
		});
	});

	// Trigger fetch when state or district changes
	$('#locationDropdown1, #locationDropdown2').on('change', function() {
		const state = $('#locationDropdown1').val();
		const district = $('#locationDropdown2').val();
		const isActiveStatus = 'Y';

		if (!state || !district) {
			$('table tbody').html('<tr><td colspan="6" class="text-center text-danger">Please select both State and District.</td></tr>');
			return;
		}

		const apiUrl = `/PropSarthiProject/api/AgentUser/getAgentsByStatusAndLocation/${isActiveStatus}/${encodeURIComponent(state)}/${encodeURIComponent(district)}`;

		$.ajax({
			url: apiUrl,
			method: 'GET',
			success: function(response) {
				if (response.status && response.data && response.data.length > 0) {
					populateAgentTable(response.data);
				} else {
					$('table tbody').html('<tr><td colspan="6" class="text-center text-warning">No active agents found for selected location.</td></tr>');
				}
			},
			error: function() {
				$('table tbody').html('<tr><td colspan="6" class="text-center text-danger">Error loading agent data.</td></tr>');
			}
		});
	});



	function populateAgentTable(agents) {
		let rows = '';
		$.each(agents, function(index, agent) {
			const statusBadge = agent.isActive === 'Y'
				? '<span class="badge rounded-pill px-3 py-1" style="background-color: #90EE90; color: black;">Active</span>'
				: '<span class="badge bg-danger rounded-pill px-3 py-1">Inactive</span>';


		

			rows += `
            <tr>
                <td class="text-center align-middle">${index + 1}</td>
                <td class="text-center align-middle">${agent.name || '-'}</td>
                <td class="text-center align-middle">${agent.districtName || '-'}</td>
                <td class="text-center align-middle">${agent.area || '-'}</td>
                <td class="text-center align-middle">${statusBadge}</td>
                <td>
  <a href="/PropSarthiProject/viewagent?cpid=${agent.cpid}" class="btn btn-sm btn-outline-info">View</a>
  </td>
  <td>  <a href="/PropSarthiProject/viewleads?cpid=${agent.cpid}" class="btn btn-sm btn-outline-info">Leads</a>
</td>
            </tr>
        `;
		});
		$('table tbody').html(rows);
	}

});



