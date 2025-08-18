$(document).ready(function() {

	const isActiveStatus = 'N';

	const apiUrl = `/PropSarthiProject/api/AreaAdmin/getAreaAdminsByStatus/${isActiveStatus}`;

	$.ajax({
		url: apiUrl,
		method: 'GET',
		success: function(response) {
			if (response.status && response.data && response.data.length > 0) {
				populateAgentTable(response.data);
			} else {
				$('table tbody').html('<tr><td colspan="6" class="text-center text-warning">No Pending Area Masters found.</td></tr>');
			}
		},
		error: function() {
			$('table tbody').html('<tr><td colspan="6" class="text-center text-danger">Error loading Area Masters data.</td></tr>');
		}
	});
});



function populateAgentTable(areaMaster) {
	let rows = '';
	$.each(areaMaster, function(index, areaMaster) {

		const statusBadge = areaMaster.isActive === 'N'
			? '<span class="badge rounded-pill px-3 py-1" style="background-color: #90EE90; color: black;">Active</span>'
			: '<span class="badge bg-danger rounded-pill px-3 py-1">Inactive</span>';
		rows += `
            <tr>
                <td class="text-center align-middle">${index + 1}</td>
                <td class="text-center align-middle">${areaMaster.name || '-'}</td>
                <td class="text-center align-middle">${areaMaster.mobile || '-'}</td>
				<td class="text-center align-middle">${areaMaster.districtName || '-'}</td>
                <td class="text-center align-middle">${areaMaster.area || '-'}</td>
				<td class="text-center align-middle">${areaMaster.updateAt|| '-'}</td>
                <td class="text-center align-middle">${statusBadge}</td>
                <td>
  <a href="/PropSarthiProject/viewPropSarthiAreaMaster?amId=${areaMaster.amId}" class="btn btn-sm btn-outline-info">View</a>
</td>
            </tr>
        `;
	});
	$('table tbody').html(rows);
}




