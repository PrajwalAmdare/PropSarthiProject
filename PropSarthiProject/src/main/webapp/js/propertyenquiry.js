$(document).ready(function () {

    // Load states on page load
    $.ajax({
        url: "/PropSarthiProject/api/AreaAdmin/getAllStatesFromAreaAdmin",
        method: "GET",
        success: function (response) {
            const $stateDropdown = $("#locationDropdown1");
            $stateDropdown.empty().append('<option value="">Select State</option>');
            if (response.status && Array.isArray(response.data)) {
                response.data.forEach(function (state) {
                    $stateDropdown.append('<option value="' + state + '">' + state + '</option>');
                });
            }
        },
        error: function () {
            console.error("Failed to load states.");
        }
    });

    // Load districts when a state is selected
    $("#locationDropdown1").on("change", function () {
        const state = $(this).val();
        const $districtDropdown = $("#locationDropdown2");

        $districtDropdown.empty().append('<option value="">Select District</option>');

        if (!state) return;

        $.ajax({
            url: "/PropSarthiProject/api/AreaAdmin/getDistrictsByStateFromAreaAdmin/" + encodeURIComponent(state),
            method: "GET",
            success: function (response) {
                if (response.status && Array.isArray(response.data)) {
                    response.data.forEach(function (district) {
                        $districtDropdown.append('<option value="' + district + '">' + district + '</option>');
                    });
                }
            },
            error: function () {
                console.error("Failed to load districts.");
            }
        });
    });

    // Fetch inquiries when both state and district are selected
    $("#locationDropdown2").on("change", function () {
        const state = $("#locationDropdown1").val();
        const district = $("#locationDropdown2").val();

        if (!state || !district) {
            $("table tbody").html('<tr><td colspan="5" class="text-center text-danger">Please select both state and district</td></tr>');
            return;
        }

        const apiUrl = `/PropSarthiProject/api/Customer/getInquiriesByStateDistrict/${encodeURIComponent(state)}/${encodeURIComponent(district)}?leadFlag=true`;

        $.ajax({
            url: apiUrl,
            method: "GET",
            success: function (response) {
                if (response.status && response.data && response.data.length > 0) {
                    populateInquiryTable(response.data);
                } else {
                    $("table tbody").html('<tr><td colspan="5" class="text-center text-warning">No inquiries found for selected filters</td></tr>');
                }
            },
            error: function () {
                $("table tbody").html('<tr><td colspan="5" class="text-center text-danger">Error loading inquiries</td></tr>');
            }
        });
    });

    // Function to populate the table
    function populateInquiryTable(inquiries) {
        let rows = "";
        $.each(inquiries, function (index, inquiry) {
            var title = (inquiry.property && inquiry.property.title) ? inquiry.property.title : '-';
            var price = (inquiry.property && inquiry.property.price) ? inquiry.property.price : '-';
            var area = (inquiry.property && inquiry.property.area) ? inquiry.property.area : '-';
            var propertyId = (inquiry.property && inquiry.property.id) ? inquiry.property.id : '';

            rows += '<tr>' +
                '<td>' + (index + 1) + '</td>' +
                '<td>' + title + '</td>' +
                '<td>' + price + '</td>' +
                '<td>' + area + '</td>' +
                '<td><a href="/PropSarthiProject/viewProperty?id=' + propertyId + '" class="btn btn-sm btn-outline-info">View</a></td>' +
                '</tr>';
        });
        $("table tbody").html(rows);
    }

});
