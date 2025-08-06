  $(document).ready(function () {
    const apiUrl = "/PropSarthiProject/api/Customer/CustomersList";

    $.ajax({
      url: apiUrl,
      type: "GET",
      dataType: "json",
      success: function (response) {
        if (response.status && response.data && response.data.length > 0) {
          let tableBody = '';
          response.data.forEach((customer, index) => {
            tableBody += `
              <tr>
                <td style="text-align:center;">${index + 1}</td>
                <td style="text-align:center;">${customer.cId}</td>
                <td style="text-align:center;">${customer.name}</td>
                <td style="text-align:center;">${customer.adrs}</td>
                <td style="text-align:center;">${customer.mobile}</td>
               
              </tr>`;
          });

          $("table tbody").html(tableBody);
        } else {
          $("table tbody").html('<tr><td colspan="5" class="text-center">No data found</td></tr>');
        }
      },
      error: function (error) {
        console.error("API Error:", error);
        $("table tbody").html('<tr><td colspan="5" class="text-center text-danger">Failed to fetch data</td></tr>');
      }
    });
  });
