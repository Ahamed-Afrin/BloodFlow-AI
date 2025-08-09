<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Send Blood Request - Blood Bank Management</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        .header-section {
            background: linear-gradient(135deg, #28a745, #20c997);
            color: white;
            padding: 2rem 0;
            margin-bottom: 2rem;
        }
        .request-form {
            background: white;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
            padding: 2rem;
            margin-bottom: 2rem;
        }
        .blood-type-selector {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(120px, 1fr));
            gap: 1rem;
            margin: 1rem 0;
        }
        .blood-type-option {
            text-align: center;
            padding: 1rem;
            border: 2px solid #dee2e6;
            border-radius: 10px;
            cursor: pointer;
            transition: all 0.3s;
            background: white;
        }
        .blood-type-option:hover {
            border-color: #28a745;
            transform: translateY(-2px);
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        }
        .blood-type-option.selected {
            border-color: #28a745;
            background-color: #28a745;
            color: white;
        }
        .blood-type-text {
            font-size: 1.5rem;
            font-weight: bold;
            margin-bottom: 0.5rem;
        }
        .priority-selector {
            display: flex;
            gap: 1rem;
            margin: 1rem 0;
        }
        .priority-option {
            flex: 1;
            text-align: center;
            padding: 1rem;
            border: 2px solid #dee2e6;
            border-radius: 10px;
            cursor: pointer;
            transition: all 0.3s;
        }
        .priority-critical {
            border-color: #dc3545;
        }
        .priority-critical.selected {
            background-color: #dc3545;
            color: white;
        }
        .priority-urgent {
            border-color: #fd7e14;
        }
        .priority-urgent.selected {
            background-color: #fd7e14;
            color: white;
        }
        .priority-normal {
            border-color: #28a745;
        }
        .priority-normal.selected {
            background-color: #28a745;
            color: white;
        }
        .hospital-card {
            border: 2px solid #dee2e6;
            border-radius: 10px;
            padding: 1rem;
            margin-bottom: 1rem;
            cursor: pointer;
            transition: all 0.3s;
            background: white;
        }
        .hospital-card:hover {
            border-color: #28a745;
            transform: translateY(-2px);
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
        }
        .hospital-card.selected {
            border-color: #28a745;
            background-color: #f8fff9;
        }
        .hospital-card.disabled {
            opacity: 0.6;
            cursor: not-allowed;
        }
        .hospital-card.disabled:hover {
            border-color: #dee2e6;
            transform: none;
            box-shadow: none;
        }
        .form-section {
            margin-bottom: 2rem;
            padding-bottom: 2rem;
            border-bottom: 1px solid #dee2e6;
        }
        .form-section:last-child {
            border-bottom: none;
            margin-bottom: 0;
        }
        .section-title {
            color: #28a745;
            font-weight: 600;
            margin-bottom: 1rem;
            display: flex;
            align-items: center;
        }
        .section-title i {
            margin-right: 0.5rem;
        }
        .quantity-input {
            display: flex;
            align-items: center;
            gap: 1rem;
        }
        .quantity-control {
            display: flex;
            align-items: center;
            border: 2px solid #dee2e6;
            border-radius: 10px;
            overflow: hidden;
        }
        .quantity-btn {
            border: none;
            background: #f8f9fa;
            padding: 0.5rem 1rem;
            cursor: pointer;
            font-size: 1.2rem;
            font-weight: bold;
        }
        .quantity-btn:hover {
            background: #e9ecef;
        }
        .quantity-display {
            padding: 0.5rem 1rem;
            background: white;
            font-weight: bold;
            min-width: 60px;
            text-align: center;
        }
        .submit-section {
            background: #f8f9fa;
            border-radius: 10px;
            padding: 2rem;
            text-align: center;
        }
    </style>
</head>
<body>
    <!-- Header Section -->
    <div class="header-section">
        <div class="container">
            <div class="row align-items-center">
                <div class="col-md-8">
                    <h1><i class="fas fa-paper-plane me-3"></i>Send Blood Request</h1>
                    <p class="mb-0">Request blood units from network hospitals</p>
                </div>
                <div class="col-md-4 text-end">
                    <a href="hospitalNetworkServlet?action=viewRequests" class="btn btn-light">
                        <i class="fas fa-list me-2"></i>View Requests
                    </a>
                </div>
            </div>
        </div>
    </div>

    <div class="container">
        <!-- Alert Messages -->
        <c:if test="${not empty message}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle me-2"></i>${message}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-circle me-2"></i>${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <!-- Blood Request Form -->
        <div class="request-form">
            <form action="hospitalNetworkServlet" method="post" id="bloodRequestForm">
                <input type="hidden" name="action" value="sendRequest">
                <input type="hidden" name="hospitalId" id="selectedHospitalId">
                <input type="hidden" name="bloodType" id="selectedBloodType">
                <input type="hidden" name="priority" id="selectedPriority" value="Normal">
                <input type="hidden" name="quantity" id="quantityValue" value="1">

                <!-- Hospital Selection Section -->
                <div class="form-section">
                    <h4 class="section-title">
                        <i class="fas fa-hospital"></i>Select Destination Hospital
                    </h4>
                    <div class="row" id="hospitalSelection">
                        <div class="col-md-4">
                            <div class="hospital-card" onclick="selectHospital('H001', this)">
                                <div class="d-flex align-items-center">
                                    <div class="me-3">
                                        <i class="fas fa-hospital fa-2x text-primary"></i>
                                    </div>
                                    <div>
                                        <h6 class="mb-1">City General Hospital</h6>
                                        <small class="text-muted">Mumbai, Maharashtra</small>
                                        <div class="mt-1">
                                            <span class="badge bg-success">Online</span>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col-md-4">
                            <div class="hospital-card" onclick="selectHospital('H002', this)">
                                <div class="d-flex align-items-center">
                                    <div class="me-3">
                                        <i class="fas fa-hospital fa-2x text-primary"></i>
                                    </div>
                                    <div>
                                        <h6 class="mb-1">St. Mary's Medical Center</h6>
                                        <small class="text-muted">Delhi, NCR</small>
                                        <div class="mt-1">
                                            <span class="badge bg-success">Online</span>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col-md-4">
                            <div class="hospital-card disabled">
                                <div class="d-flex align-items-center">
                                    <div class="me-3">
                                        <i class="fas fa-hospital fa-2x text-muted"></i>
                                    </div>
                                    <div>
                                        <h6 class="mb-1">Apollo Healthcare</h6>
                                        <small class="text-muted">Bangalore, Karnataka</small>
                                        <div class="mt-1">
                                            <span class="badge bg-secondary">Offline</span>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Blood Type Selection Section -->
                <div class="form-section">
                    <h4 class="section-title">
                        <i class="fas fa-tint"></i>Select Blood Type
                    </h4>
                    <div class="blood-type-selector">
                        <div class="blood-type-option" onclick="selectBloodType('A+', this)">
                            <div class="blood-type-text">A+</div>
                            <small>A Positive</small>
                        </div>
                        <div class="blood-type-option" onclick="selectBloodType('A-', this)">
                            <div class="blood-type-text">A-</div>
                            <small>A Negative</small>
                        </div>
                        <div class="blood-type-option" onclick="selectBloodType('B+', this)">
                            <div class="blood-type-text">B+</div>
                            <small>B Positive</small>
                        </div>
                        <div class="blood-type-option" onclick="selectBloodType('B-', this)">
                            <div class="blood-type-text">B-</div>
                            <small>B Negative</small>
                        </div>
                        <div class="blood-type-option" onclick="selectBloodType('AB+', this)">
                            <div class="blood-type-text">AB+</div>
                            <small>AB Positive</small>
                        </div>
                        <div class="blood-type-option" onclick="selectBloodType('AB-', this)">
                            <div class="blood-type-text">AB-</div>
                            <small>AB Negative</small>
                        </div>
                        <div class="blood-type-option" onclick="selectBloodType('O+', this)">
                            <div class="blood-type-text">O+</div>
                            <small>O Positive</small>
                        </div>
                        <div class="blood-type-option" onclick="selectBloodType('O-', this)">
                            <div class="blood-type-text">O-</div>
                            <small>O Negative</small>
                        </div>
                    </div>
                </div>

                <!-- Quantity Selection Section -->
                <div class="form-section">
                    <h4 class="section-title">
                        <i class="fas fa-calculator"></i>Specify Quantity
                    </h4>
                    <div class="row">
                        <div class="col-md-6">
                            <label class="form-label">Number of Units Required</label>
                            <div class="quantity-input">
                                <div class="quantity-control">
                                    <button type="button" class="quantity-btn" onclick="changeQuantity(-1)">-</button>
                                    <div class="quantity-display" id="quantityDisplay">1</div>
                                    <button type="button" class="quantity-btn" onclick="changeQuantity(1)">+</button>
                                </div>
                                <span class="text-muted">units</span>
                            </div>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label">Alternative Input</label>
                            <input type="number" class="form-control" min="1" max="50" value="1" 
                                   onchange="setQuantity(this.value)" placeholder="Enter quantity">
                        </div>
                    </div>
                </div>

                <!-- Priority Selection Section -->
                <div class="form-section">
                    <h4 class="section-title">
                        <i class="fas fa-exclamation-triangle"></i>Set Priority Level
                    </h4>
                    <div class="priority-selector">
                        <div class="priority-option priority-critical" onclick="selectPriority('Critical', this)">
                            <i class="fas fa-exclamation-circle fa-2x mb-2"></i>
                            <h6>Critical</h6>
                            <small>Immediate attention required</small>
                        </div>
                        <div class="priority-option priority-urgent" onclick="selectPriority('Urgent', this)">
                            <i class="fas fa-clock fa-2x mb-2"></i>
                            <h6>Urgent</h6>
                            <small>High priority request</small>
                        </div>
                        <div class="priority-option priority-normal selected" onclick="selectPriority('Normal', this)">
                            <i class="fas fa-check-circle fa-2x mb-2"></i>
                            <h6>Normal</h6>
                            <small>Standard request</small>
                        </div>
                    </div>
                </div>

                <!-- Additional Details Section -->
                <div class="form-section">
                    <h4 class="section-title">
                        <i class="fas fa-clipboard"></i>Additional Details
                    </h4>
                    <div class="row">
                        <div class="col-md-6">
                            <label class="form-label">Patient Case Reference</label>
                            <input type="text" class="form-control" name="caseReference" 
                                   placeholder="Enter patient case ID or reference">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label">Expected Delivery Time</label>
                            <select class="form-select" name="deliveryTime">
                                <option value="immediate">Immediate (Within 1 hour)</option>
                                <option value="urgent">Urgent (Within 4 hours)</option>
                                <option value="standard" selected>Standard (Within 24 hours)</option>
                                <option value="scheduled">Scheduled (Specify time)</option>
                            </select>
                        </div>
                    </div>
                    <div class="row mt-3">
                        <div class="col-12">
                            <label class="form-label">Special Instructions</label>
                            <textarea class="form-control" name="specialInstructions" rows="3" 
                                      placeholder="Any special handling requirements or additional notes..."></textarea>
                        </div>
                    </div>
                </div>

                <!-- Submit Section -->
                <div class="submit-section">
                    <h5 class="mb-3">Review Your Request</h5>
                    <div class="row mb-3">
                        <div class="col-md-3">
                            <strong>Hospital:</strong>
                            <div id="reviewHospital" class="text-muted">Not selected</div>
                        </div>
                        <div class="col-md-2">
                            <strong>Blood Type:</strong>
                            <div id="reviewBloodType" class="text-muted">Not selected</div>
                        </div>
                        <div class="col-md-2">
                            <strong>Quantity:</strong>
                            <div id="reviewQuantity" class="text-muted">1 unit</div>
                        </div>
                        <div class="col-md-2">
                            <strong>Priority:</strong>
                            <div id="reviewPriority" class="text-muted">Normal</div>
                        </div>
                        <div class="col-md-3">
                            <strong>Status:</strong>
                            <div id="formStatus" class="text-danger">Incomplete</div>
                        </div>
                    </div>
                    <button type="submit" class="btn btn-success btn-lg" id="submitBtn" disabled>
                        <i class="fas fa-paper-plane me-2"></i>Send Blood Request
                    </button>
                    <button type="reset" class="btn btn-outline-secondary btn-lg ms-2" onclick="resetForm()">
                        <i class="fas fa-undo me-2"></i>Reset Form
                    </button>
                </div>
            </form>
        </div>
    </div>

    <script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0/js/bootstrap.bundle.min.js"></script>
    <script>
        let currentQuantity = 1;
        let selectedHospital = null;
        let selectedBloodType = null;
        let selectedPriority = 'Normal';

        function selectHospital(hospitalId, element) {
            // Don't allow selection of disabled hospitals
            if (element.classList.contains('disabled')) {
                return;
            }

            // Remove previous selection
            document.querySelectorAll('.hospital-card').forEach(card => {
                card.classList.remove('selected');
            });

            // Add selection to clicked hospital
            element.classList.add('selected');
            selectedHospital = hospitalId;
            document.getElementById('selectedHospitalId').value = hospitalId;
            
            // Update review section
            const hospitalName = element.querySelector('h6').textContent;
            document.getElementById('reviewHospital').textContent = hospitalName;
            
            updateFormStatus();
        }

        function selectBloodType(bloodType, element) {
            // Remove previous selection
            document.querySelectorAll('.blood-type-option').forEach(option => {
                option.classList.remove('selected');
            });

            // Add selection to clicked blood type
            element.classList.add('selected');
            selectedBloodType = bloodType;
            document.getElementById('selectedBloodType').value = bloodType;
            
            // Update review section
            document.getElementById('reviewBloodType').textContent = bloodType;
            
            updateFormStatus();
        }

        function selectPriority(priority, element) {
            // Remove previous selection
            document.querySelectorAll('.priority-option').forEach(option => {
                option.classList.remove('selected');
            });

            // Add selection to clicked priority
            element.classList.add('selected');
            selectedPriority = priority;
            document.getElementById('selectedPriority').value = priority;
            
            // Update review section
            document.getElementById('reviewPriority').textContent = priority;
        }

        function changeQuantity(delta) {
            const newQuantity = currentQuantity + delta;
            if (newQuantity >= 1 && newQuantity <= 50) {
                setQuantity(newQuantity);
            }
        }

        function setQuantity(quantity) {
            quantity = parseInt(quantity);
            if (quantity >= 1 && quantity <= 50) {
                currentQuantity = quantity;
                document.getElementById('quantityDisplay').textContent = quantity;
                document.getElementById('quantityValue').value = quantity;
                document.getElementById('reviewQuantity').textContent = quantity + ' unit' + (quantity > 1 ? 's' : '');
                
                // Update alternative input
                document.querySelector('input[type="number"]').value = quantity;
            }
        }

        function updateFormStatus() {
            const isComplete = selectedHospital && selectedBloodType;
            const statusElement = document.getElementById('formStatus');
            const submitBtn = document.getElementById('submitBtn');
            
            if (isComplete) {
                statusElement.textContent = 'Ready to submit';
                statusElement.className = 'text-success';
                submitBtn.disabled = false;
            } else {
                statusElement.textContent = 'Incomplete';
                statusElement.className = 'text-danger';
                submitBtn.disabled = true;
            }
        }

        function resetForm() {
            // Reset selections
            selectedHospital = null;
            selectedBloodType = null;
            selectedPriority = 'Normal';
            currentQuantity = 1;

            // Clear visual selections
            document.querySelectorAll('.hospital-card').forEach(card => {
                card.classList.remove('selected');
            });
            document.querySelectorAll('.blood-type-option').forEach(option => {
                option.classList.remove('selected');
            });
            document.querySelectorAll('.priority-option').forEach(option => {
                option.classList.remove('selected');
            });

            // Reset normal priority as default
            document.querySelector('.priority-normal').classList.add('selected');

            // Reset hidden inputs
            document.getElementById('selectedHospitalId').value = '';
            document.getElementById('selectedBloodType').value = '';
            document.getElementById('selectedPriority').value = 'Normal';
            document.getElementById('quantityValue').value = '1';

            // Reset review section
            document.getElementById('reviewHospital').textContent = 'Not selected';
            document.getElementById('reviewBloodType').textContent = 'Not selected';
            document.getElementById('reviewQuantity').textContent = '1 unit';
            document.getElementById('reviewPriority').textContent = 'Normal';

            // Reset quantity display
            document.getElementById('quantityDisplay').textContent = '1';
            document.querySelector('input[type="number"]').value = '1';

            updateFormStatus();
        }

        // Form validation before submit
        document.getElementById('bloodRequestForm').addEventListener('submit', function(e) {
            if (!selectedHospital || !selectedBloodType) {
                e.preventDefault();
                alert('Please select both a hospital and blood type before submitting the request.');
                return false;
            }
        });

        // Initialize form status
        updateFormStatus();
    </script>
</body>
</html>