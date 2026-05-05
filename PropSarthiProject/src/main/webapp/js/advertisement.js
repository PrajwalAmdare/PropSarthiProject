// Preview selected banner image
function bannerImagesPreviews() {
    let preview = document.getElementById("bannerImagesPreview");
    let file = document.getElementById("bannerImages").files[0];

    if (file) {
        preview.src = URL.createObjectURL(file);
        preview.style.height = "250px";
        preview.style.width = "100%";
        preview.style.margin = "0px";
        preview.style.borderRadius = "20px";
    }
}

$(document).ready(function () {
    fetchBannerImages();

    $('#saveBtn').click(function (event) {
        event.preventDefault();

        // Create a FormData object
        var formData = new FormData();

        // Get the file from the input field
        var fileInput = $('#bannerImages')[0].files[0];
        if (!fileInput) {
            alert("Please select a file before submitting.");
            return;
        }

        // Append the file to the FormData object with key 'photo'
        formData.append("photo", fileInput);

        // Perform AJAX request
        $.ajax({
            type: 'POST',
            url: 'api/Banner/saveBannerImage', // Spring Boot endpoint
            data: formData,
            processData: false,
            contentType: false,
            success: function (response) {
                alert(response.message); 
                location.reload();
            },
            error: function (xhr, status, error) {
                console.log(xhr.responseText);
                alert('An error occurred while saving the data.');
            }
        });
    });
});

// Fetch all banner images
$(document).ready(function () {
	fetchBannerImages();
	});
function fetchBannerImages() {
    $.ajax({
        url: 'api/Banner/getAllBannerImages',
        type: 'GET',
        dataType: 'json',
        success: function (response) {
			if ((response.status === true || response.message === 'Success') 
			        && response.data && response.data.length > 0) {
                let bannerTableBody = $('#bannerTableBody');
                bannerTableBody.empty();

                $.each(response.data, function (index, item) {
                    let row = $('<tr></tr>'); 

                    // Sr No
                    row.append('<td>' + (index + 1) + '</td>');

                    // Image column
                    let imgCell = $('<td></td>');
                    let img = $('<img />')
                        .attr('src', item.bannerImages ? `/PropSarthiProject/images/${item.bannerImages}` : 'upload/upload.jpeg')
                        .attr('alt', 'Advertisement Image')
                        .css({
                            width: '300px',
                            height: 'auto',
                            cursor: 'pointer',
                            border: '1px solid #ddd',
                            borderRadius: '4px',
                            padding: '5px'
                        });
                    imgCell.append(img);
                    row.append(imgCell);

                    // Action column (Delete button)
                    let actionCell = $('<td></td>');
                    let deleteButton = $('<button></button>')
                        .addClass('btn btn-danger')
                        .text('Delete')
                        .on('click', function () {
                            deleteBannerImage(item.id, row);
                        });

                    actionCell.append(deleteButton);
                    row.append(actionCell);

                    bannerTableBody.append(row);
                });
            } else {
                console.error('No Advertisement images found.');
            }
        },
        error: function (xhr, status, error) {
            console.error('Error fetching Advertisement images:', error);
        }
    });
}
// Delete banner image
function deleteBannerImage(id, row) {
    if (confirm('Are you sure you want to delete this Advertisement image?')) {
        $.ajax({
            url: 'api/Banner/deleteBannerImage/' + id,
            type: 'DELETE',
            data: { id: id },
            success: function (response) {
                if (response.status === true || response.message === 'Success'){
                    alert('Advertisement image deleted successfully.');
                    row.remove();
					location.reload();
                } else {
                    alert('Failed to delete Advertisement image: ' + response.message);
                }
            },
            error: function (xhr, status, error) {
                console.error('Error deleting Advertisement image:', error);
                alert('An error occurred while deleting the Advertisement image.');
            }
        });
    }
}
