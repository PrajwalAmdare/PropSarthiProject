document.addEventListener("DOMContentLoaded", function () {
  const sendOtpUrl = "/PropSarthiProject/api/Admin/SendOTP";
  const verifyOtpUrl = "/PropSarthiProject/api/Admin/VerifyOTPandLogin";

  const mobileInput = document.getElementById("mobileInput");
  const otpInput = document.getElementById("otpInput");
  const loginBtn = document.getElementById("loginBtn");
  const sendOtpBtn = document.getElementById("sendOtpBtn");
  const resendOtpLink = document.getElementById("resendOtpLink");
  const loader = document.getElementById("loader");

  function showLoader(show) {
    loader.style.display = show ? "block" : "none";
  }

  sendOtpBtn.addEventListener("click", () => {
    const mobileNo = mobileInput.value.trim();
    if (mobileNo.length === 10) {
      sendOTP(mobileNo);
    } else {
      alert("Please enter a valid 10-digit mobile number.");
    }
  });


  loginBtn.addEventListener("click", () => {
    const mobileNo = mobileInput.value.trim();
    const otp = otpInput.value.trim();

    if (mobileNo.length !== 10 || otp.length !== 4) {
      alert("Please enter a valid mobile number and 4-digit OTP.");
      return;
    }

    verifyOTP(mobileNo, otp);
  });

  function sendOTP(mobileNo) {
    showLoader(true);
    fetch(sendOtpUrl + "?MobileNo=" + encodeURIComponent(mobileNo), {
      method: "POST",
    })
      .then((res) => res.json())
      .then((data) => {
        showLoader(false);
        if (data.status) {
          alert("OTP sent successfully to " + mobileNo);
        } else {
          alert("Failed to send OTP: " + data.message);
        }
      })
      .catch((err) => {
        showLoader(false);
        console.error("Error sending OTP:", err);
        alert("Something went wrong while sending OTP.");
      });
  }

  function verifyOTP(mobileNo, otp) {
    showLoader(true);
    const formData = new URLSearchParams();
    formData.append("MobileNo", mobileNo);
    formData.append("otp", otp);

    fetch(verifyOtpUrl, {
      method: "POST",
      headers: {
        "Content-Type": "application/x-www-form-urlencoded",
      },
      body: formData.toString(),
    })
      .then((res) => res.json())
      .then((data) => {
        showLoader(false);
		if (data.status) {
		  const adminData = data.data;

		  // Store details in sessionStorage
		  sessionStorage.setItem("adminId", adminData.adminId);
		  sessionStorage.setItem("mobile", adminData.mobile);
		  sessionStorage.setItem("isActive", adminData.isActive);
		  sessionStorage.setItem("id", adminData.id);
          alert("Welcome " + adminData.adminId + "!");
		  alert("Login successful!");
		  window.location.href = "/PropSarthiProject/index";
		
        } else {
          alert("OTP verification failed: " + data.message);
        }
      })
      .catch((err) => {
        showLoader(false);
        console.error("Error verifying OTP:", err);
        alert("Something went wrong during login.");
      });
  }
});




