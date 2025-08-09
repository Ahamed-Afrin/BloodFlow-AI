<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hospital Registration - BloodFlowAI</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        :root {
            --primary-color: #e74c3c;
            --secondary-color: #c0392b;
            --accent-color: #f8f9fa;
            --text-dark: #2c3e50;
            --success-color: #27ae60;
            --warning-color: #f39c12;
        }

        body {
            background: url("blood.jpg");
            min-height: 50px;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .registration-container {
            max-width: 900px;
            margin: 2rem auto;
            padding: 0 1rem;
        }

        .card {
            border: none;
            border-radius: 20px;
            box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
            overflow: hidden;
            backdrop-filter: blur(10px);
            background: rgba(255, 255, 255, 0.95);
        }

        .card-header {
            background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
            color: white;
            padding: 2rem;
            text-align: center;
            border-bottom: none;
        }

        .card-header h2 {
            margin: 0;
            font-weight: 700;
            font-size: 2rem;
        }

        .card-header p {
            margin: 0.5rem 0 0 0;
            opacity: 0.9;
        }

        .card-body {
            padding: 2rem;
        }

        .form-label {
            font-weight: 600;
            color: var(--text-dark);
            margin-bottom: 0.5rem;
        }

        .form-control, .form-select {
            border: 2px solid #e1e8ed;
            border-radius: 10px;
            padding: 0.75rem 1rem;
            transition: all 0.3s ease;
            font-size: 0.95rem;
        }

        .form-control:focus, .form-select:focus {
            border-color: var(--primary-color);
            box-shadow: 0 0 0 0.2rem rgba(231, 76, 60, 0.15);
            outline: none;
        }

        .form-control.is-valid {
            border-color: var(--success-color);
        }

        .form-control.is-invalid {
            border-color: #dc3545;
        }

        .input-group-text {
            border: 2px solid #e1e8ed;
            border-right: none;
            background-color: #f8f9fa;
            border-radius: 10px 0 0 10px;
        }

        .input-group .form-control {
            border-left: none;
            border-radius: 0 10px 10px 0;
        }

        .btn-primary {
            background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
            border: none;
            border-radius: 10px;
            padding: 0.75rem 2rem;
            font-weight: 600;
            text-transform: uppercase;
            letter-spacing: 0.5px;
            transition: all 0.3s ease;
        }

        .btn-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 25px rgba(231, 76, 60, 0.3);
        }

        .btn-outline-secondary {
            border: 2px solid #6c757d;
            border-radius: 10px;
            padding: 0.75rem 2rem;
            font-weight: 600;
            transition: all 0.3s ease;
        }

        .alert {
            border: none;
            border-radius: 10px;
            padding: 1rem 1.5rem;
            margin-bottom: 1.5rem;
        }

        .alert-danger {
            background-color: #ffeaea;
            color: #721c24;
            border-left: 4px solid #dc3545;
        }

        .alert-success {
            background-color: #d4edda;
            color: #155724;
            border-left: 4px solid var(--success-color);
        }

        .form-check-input:checked {
            background-color: var(--primary-color);
            border-color: var(--primary-color);
        }

        .form-text {
            font-size: 0.85rem;
            color: #6c757d;
        }

        .validation-feedback {
            font-size: 0.85rem;
            margin-top: 0.25rem;
        }

        .valid-feedback {
            color: var(--success-color);
        }

        .invalid-feedback {
            color: #dc3545;
        }

        .location-section {
            background: #f8f9fa;
            border-radius: 10px;
            padding: 1.5rem;
            margin: 1rem 0;
        }

        .section-title {
            color: var(--text-dark);
            font-weight: 600;
            margin-bottom: 1rem;
            display: flex;
            align-items: center;
            gap: 0.5rem;
        }

        @media (max-width: 768px) {
            .registration-container {
                margin: 1rem auto;
                padding: 0 0.5rem;
            }
            
            .card-body {
                padding: 1.5rem;
            }
            
            .card-header {
                padding: 1.5rem;
            }
            
            .card-header h2 {
                font-size: 1.5rem;
            }
        }

        .spinner-border-sm {
            width: 1rem;
            height: 1rem;
        }

        .loading {
            pointer-events: none;
            opacity: 0.7;
        }
    </style>
</head>
<body>
    <div class="registration-container">
        <div class="card">
            <div class="card-header">
                <h2><i class="fas fa-hospital-alt me-2"></i>Hospital Registration</h2>
                <p>Join the BloodFlowAI Network - Save Lives Through AI-Powered Blood Management</p>
            </div>
            
            <div class="card-body">
                <!-- Error/Success Messages -->
                <c:if test="${not empty errorMessage}">
                    <div class="alert alert-danger" role="alert">
                        <i class="fas fa-exclamation-triangle me-2"></i>${errorMessage}
                    </div>
                </c:if>
                
                <c:if test="${not empty successMessage}">
                    <div class="alert alert-success" role="alert">
                        <i class="fas fa-check-circle me-2"></i>${successMessage}
                    </div>
                </c:if>

                <form id="registrationForm" action="${pageContext.request.contextPath}/HospitalController" method="post" novalidate>
                    <input type="hidden" name="action" value="register">
                    
                    <!-- Hospital Basic Information -->
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label for="name" class="form-label">
                                <i class="fas fa-hospital me-1"></i>Hospital Name *
                            </label>
                            <input type="text" class="form-control" id="name" name="name" 
                                   placeholder="Enter hospital name" required maxlength="100">
                            <div class="invalid-feedback">Please provide a valid hospital name.</div>
                        </div>
                        
                        <div class="col-md-6 mb-3">
                            <label for="hospitalType" class="form-label">
                                <i class="fas fa-building me-1"></i>Hospital Type *
                            </label>
                            <select class="form-select" id="hospitalType" name="hospitalType" required>
                                <option value="">Select Type</option>
                                <option value="Government">Government</option>
                                <option value="Private">Private</option>
                                <option value="NGO">NGO/Trust</option>
                                <option value="Corporate">Corporate</option>
                            </select>
                            <div class="invalid-feedback">Please select hospital type.</div>
                        </div>
                    </div>

                    <div class="row">
                        <div class="col-md-8 mb-3">
                            <label for="location" class="form-label">
                                <i class="fas fa-map-marker-alt me-1"></i>Complete Address *
                            </label>
                            <textarea class="form-control" id="location" name="location" rows="2"
                                      placeholder="Enter complete hospital address" required maxlength="200"></textarea>
                            <div class="invalid-feedback">Please provide hospital address.</div>
                        </div>
                        
                        <div class="col-md-4 mb-3">
                            <label for="capacity" class="form-label">
                                <i class="fas fa-bed me-1"></i>Bed Capacity *
                            </label>
                            <input type="number" class="form-control" id="capacity" name="capacity" 
                                   placeholder="No. of beds" required min="1" max="10000">
                            <div class="invalid-feedback">Please enter valid capacity.</div>
                        </div>
                    </div>

                    <!-- Location Details -->
                    <div class="location-section">
                        <h5 class="section-title">
                            <i class="fas fa-globe-asia"></i>Location Details
                        </h5>
                        
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label for="district" class="form-label">District *</label>
                                <input type="text" class="form-control" id="district" name="district" 
                                       placeholder="Enter district" required maxlength="50">
                                <div class="invalid-feedback">Please enter district.</div>
                            </div>
                            
                            <div class="col-md-6 mb-3">
                                <label for="state" class="form-label">State *</label>
                                <select class="form-select" id="state" name="state" required>
                                    <option value="">Select State</option>
                                    <option value="Andhra Pradesh">Andhra Pradesh</option>
                                    <option value="Arunachal Pradesh">Arunachal Pradesh</option>
                                    <option value="Assam">Assam</option>
                                    <option value="Bihar">Bihar</option>
                                    <option value="Chhattisgarh">Chhattisgarh</option>
                                    <option value="Goa">Goa</option>
                                    <option value="Gujarat">Gujarat</option>
                                    <option value="Haryana">Haryana</option>
                                    <option value="Himachal Pradesh">Himachal Pradesh</option>
                                    <option value="Jharkhand">Jharkhand</option>
                                    <option value="Karnataka">Karnataka</option>
                                    <option value="Kerala">Kerala</option>
                                    <option value="Madhya Pradesh">Madhya Pradesh</option>
                                    <option value="Maharashtra">Maharashtra</option>
                                    <option value="Manipur">Manipur</option>
                                    <option value="Meghalaya">Meghalaya</option>
                                    <option value="Mizoram">Mizoram</option>
                                    <option value="Nagaland">Nagaland</option>
                                    <option value="Odisha">Odisha</option>
                                    <option value="Punjab">Punjab</option>
                                    <option value="Rajasthan">Rajasthan</option>
                                    <option value="Sikkim">Sikkim</option>
                                    <option value="Tamil Nadu">Tamil Nadu</option>
                                    <option value="Telangana">Telangana</option>
                                    <option value="Tripura">Tripura</option>
                                    <option value="Uttar Pradesh">Uttar Pradesh</option>
                                    <option value="Uttarakhand">Uttarakhand</option>
                                    <option value="West Bengal">West Bengal</option>
                                </select>
                                <div class="invalid-feedback">Please select state.</div>
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label for="latitude" class="form-label">
                                    <i class="fas fa-crosshairs me-1"></i>Latitude (Optional)
                                </label>
                                <input type="number" class="form-control" id="latitude" name="latitude" 
                                       step="any" placeholder="e.g., 12.9716">
                                <div class="form-text">For accurate location mapping</div>
                            </div>
                            
                            <div class="col-md-6 mb-3">
                                <label for="longitude" class="form-label">
                                    <i class="fas fa-crosshairs me-1"></i>Longitude (Optional)
                                </label>
                                <input type="number" class="form-control" id="longitude" name="longitude" 
                                       step="any" placeholder="e.g., 77.5946">
                                <div class="form-text">For accurate location mapping</div>
                            </div>
                        </div>
                        
                        <div class="text-center">
                            <button type="button" class="btn btn-outline-secondary btn-sm" id="getLocationBtn">
                                <i class="fas fa-location-arrow me-1"></i>Get My Location
                            </button>
                        </div>
                    </div>

                    <!-- Contact Information -->
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label for="contactNumber" class="form-label">
                                <i class="fas fa-phone me-1"></i>Contact Number *
                            </label>
                            <div class="input-group">
                                <span class="input-group-text">+91</span>
                                <input type="tel" class="form-control" id="contactNumber" name="contactNumber" 
                                       placeholder="10-digit mobile number" required pattern="[0-9]{10}" maxlength="10">
                                <div class="invalid-feedback">Please enter a valid 10-digit mobile number.</div>
                            </div>
                        </div>
                        
                        <div class="col-md-6 mb-3">
                            <label for="email" class="form-label">
                                <i class="fas fa-envelope me-1"></i>Email Address *
                            </label>
                            <input type="email" class="form-control" id="email" name="email" 
                                   placeholder="hospital@example.com" required maxlength="100">
                            <div class="invalid-feedback">Please provide a valid email address.</div>
                            <div class="valid-feedback">Email is available!</div>
                        </div>
                    </div>

                    <!-- License Information -->
                    <div class="row">
                        <div class="col-md-12 mb-3">
                            <label for="licenseNumber" class="form-label">
                                <i class="fas fa-certificate me-1"></i>Hospital License Number *
                            </label>
                            <input type="text" class="form-control" id="licenseNumber" name="licenseNumber" 
                                   placeholder="Enter valid license number" required maxlength="50">
                            <div class="invalid-feedback">Please provide hospital license number.</div>
                            <div class="valid-feedback">License number is available!</div>
                            <div class="form-text">Enter your official hospital registration/license number</div>
                        </div>
                    </div>

                    <!-- Blood Bank Information -->
                    <div class="form-check mb-4">
                        <input class="form-check-input" type="checkbox" id="bloodBankAvailable" name="bloodBankAvailable">
                        <label class="form-check-label" for="bloodBankAvailable">
                            <i class="fas fa-tint me-1"></i>
                            <strong>We have an active Blood Bank facility</strong>
                        </label>
                        <div class="form-text">Check this if your hospital has blood collection, storage, and distribution facilities</div>
                    </div>

                    <!-- Password Section -->
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label for="password" class="form-label">
                                <i class="fas fa-lock me-1"></i>Password *
                            </label>
                            <input type="password" class="form-control" id="password" name="password" 
                                   placeholder="Create strong password" >
                            <div class="invalid-feedback">Password must be at least 8 characters long.</div>
                            <div class="form-text">Minimum 8 characters with letters and numbers</div>
                        </div>
                        
                        <div class="col-md-6 mb-3">
                            <label for="confirmPassword" class="form-label">
                                <i class="fas fa-lock me-1"></i>Confirm Password *
                            </label>
                            <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" 
                                   placeholder="Confirm your password" required>
                            <div class="invalid-feedback">Passwords do not match.</div>
                        </div>
                    </div>

                    <!-- Submit Button -->
                    <div class="d-grid gap-2 d-md-flex justify-content-md-center mt-4">
                        <button type="submit" class="btn btn-primary btn-lg me-md-2" id="submitBtn">
                            <i class="fas fa-user-plus me-2"></i>Register Hospital
                        </button>
                        <a href="/WEB-INF/views/Hospitallogin.jsp" 
                           class="btn btn-outline-secondary btn-lg">
                            <i class="fas fa-sign-in-alt me-2"></i>Already Registered? Login
                        </a>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0/js/bootstrap.bundle.min.js"></script>
    <script>
        // Form validation and AJAX checks
        document.addEventListener('DOMContentLoaded', function() {
            const form = document.getElementById('registrationForm');
            const emailInput = document.getElementById('email');
            const licenseInput = document.getElementById('licenseNumber');
            const passwordInput = document.getElementById('password');
            const confirmPasswordInput = document.getElementById('confirmPassword');
            const contactInput = document.getElementById('contactNumber');
            const submitBtn = document.getElementById('submitBtn');
            const getLocationBtn = document.getElementById('getLocationBtn');

            // Email validation with AJAX
            let emailTimeout;
            emailInput.addEventListener('input', function() {
                clearTimeout(emailTimeout);
                const email = this.value.trim();
                
                if (email && isValidEmail(email)) {
                    emailTimeout = setTimeout(() => {
                        checkEmailAvailability(email);
                    }, 500);
                } else {
                    this.classList.remove('is-valid', 'is-invalid');
                }
            });

            // License validation with AJAX
            let licenseTimeout;
            licenseInput.addEventListener('input', function() {
                clearTimeout(licenseTimeout);
                const license = this.value.trim();
                
                if (license.length >= 3) {
                    licenseTimeout = setTimeout(() => {
                        checkLicenseAvailability(license);
                    }, 500);
                } else {
                    this.classList.remove('is-valid', 'is-invalid');
                }
            });

            // Password confirmation validation
            function validatePasswordConfirmation() {
                const password = passwordInput.value;
                const confirmPassword = confirmPasswordInput.value;
                
                if (confirmPassword && password !== confirmPassword) {
                    confirmPasswordInput.classList.add('is-invalid');
                    confirmPasswordInput.classList.remove('is-valid');
                } else if (confirmPassword) {
                    confirmPasswordInput.classList.add('is-valid');
                    confirmPasswordInput.classList.remove('is-invalid');
                }
            }

            passwordInput.addEventListener('input', validatePasswordConfirmation);
            confirmPasswordInput.addEventListener('input', validatePasswordConfirmation);

            // Contact number validation
            contactInput.addEventListener('input', function() {
                const contact = this.value;
                if (contact.match(/^\d{10}$/)) {
                    this.classList.add('is-valid');
                    this.classList.remove('is-invalid');
                } else if (contact.length > 0) {
                    this.classList.add('is-invalid');
                    this.classList.remove('is-valid');
                } else {
                    this.classList.remove('is-valid', 'is-invalid');
                }
            });

            // Get location functionality
            getLocationBtn.addEventListener('click', function() {
                if (navigator.geolocation) {
                    this.innerHTML = '<i class="fas fa-spinner fa-spin me-1"></i>Getting Location...';
                    this.disabled = true;

                    navigator.geolocation.getCurrentPosition(
                        function(position) {
                            document.getElementById('latitude').value = position.coords.latitude.toFixed(6);
                            document.getElementById('longitude').value = position.coords.longitude.toFixed(6);
                            
                            getLocationBtn.innerHTML = '<i class="fas fa-check me-1"></i>Location Retrieved';
                            getLocationBtn.classList.remove('btn-outline-secondary');
                            getLocationBtn.classList.add('btn-outline-success');
                            
                            setTimeout(() => {
                                getLocationBtn.innerHTML = '<i class="fas fa-location-arrow me-1"></i>Get My Location';
                                getLocationBtn.classList.remove('btn-outline-success');
                                getLocationBtn.classList.add('btn-outline-secondary');
                                getLocationBtn.disabled = false;
                            }, 3000);
                        },
                        function(error) {
                            alert('Error getting location: ' + error.message);
                            getLocationBtn.innerHTML = '<i class="fas fa-location-arrow me-1"></i>Get My Location';
                            getLocationBtn.disabled = false;
                        }
                    );
                } else {
                    alert('Geolocation is not supported by this browser.');
                }
            });

            // Form submission with loading state
            form.addEventListener('submit', function(e) {
                if (!form.checkValidity()) {
                    e.preventDefault();
                    e.stopPropagation();
                }
                
                form.classList.add('was-validated');
                
                if (form.checkValidity()) {
                    submitBtn.innerHTML = '<i class="fas fa-spinner fa-spin me-2"></i>Registering...';
                    submitBtn.disabled = true;
                    form.classList.add('loading');
                }
            });

            // Helper functions
            function isValidEmail(email) {
                const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
                return emailRegex.test(email);
            }

            function checkEmailAvailability(email) {
                fetch('${pageContext.request.contextPath}/HospitalController', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded',
                    },
                    body: 'action=checkEmail&email=' + encodeURIComponent(email)
                })
                .then(response => response.json())
                .then(data => {
                    if (data.available) {
                        emailInput.classList.add('is-valid');
                        emailInput.classList.remove('is-invalid');
                    } else {
                        emailInput.classList.add('is-invalid');
                        emailInput.classList.remove('is-valid');
                    }
                })
                .catch(error => {
                    console.error('Error checking email:', error);
                });
            }

            function checkLicenseAvailability(license) {
                fetch('${pageContext.request.contextPath}/HospitalController', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded',
                    },
                    body: 'action=checkLicense&licenseNumber=' + encodeURIComponent(license)
                })
                .then(response => response.json())
                .then(data => {
                    if (data.available) {
                        licenseInput.classList.add('is-valid');
                        licenseInput.classList.remove('is-invalid');
                    } else {
                        licenseInput.classList.add('is-invalid');
                        licenseInput.classList.remove('is-valid');
                    }
                })
                .catch(error => {
                    console.error('Error checking license:', error);
                });
            }
        });
    </script>
</body>
</html>