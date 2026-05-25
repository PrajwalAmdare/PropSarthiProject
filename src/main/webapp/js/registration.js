document.getElementById('registrationForm').addEventListener('submit', function(e) {
    e.preventDefault();

    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;
    const mobile = document.getElementById('mobile').value;
    const password = document.getElementById('password').value;
    const adminId = document.getElementById('adminId').value;

    const messageDiv = document.getElementById('message');
    const loader = document.getElementById('loader');
    const registerBtn = document.getElementById('registerBtn');

    // Basic validation
    if (mobile.length !== 10) {
        showMessage('Please enter a valid 10-digit mobile number', 'error');
        return;
    }

    // Show loader
    loader.style.display = 'block';
    registerBtn.style.display = 'none';
    messageDiv.style.display = 'none';

    const formData = new FormData();
    formData.append('name', name);
    formData.append('email', email);
    formData.append('mobile', mobile);
    formData.append('password', password);
    if (adminId) {
        formData.append('adminId', adminId);
    }

    fetch('api/Admin/Register', {
        method: 'POST',
        body: formData
    })
    .then(response => response.json())
    .then(data => {
        loader.style.display = 'none';
        registerBtn.style.display = 'block';

        if (data.status) {
            showMessage('Registration successful! Redirecting to login...', 'success');
            setTimeout(() => {
                window.location.href = './';
            }, 1000);
        } else {
            showMessage(data.message || 'Registration failed', 'error');
        }
    })
    .catch(error => {
        loader.style.display = 'none';
        registerBtn.style.display = 'block';
        showMessage('An error occurred. Please try again.', 'error');
        console.error('Error:', error);
    });
});

function showMessage(text, type) {
    const messageDiv = document.getElementById('message');
    messageDiv.textContent = text;
    messageDiv.className = type;
    messageDiv.style.display = 'block';
}
