<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Network Blood Requests - Blood Bank Management</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        .header-section {
            background: linear-gradient(135deg, #dc3545, #c82333);
            color: white;
            padding: 2rem 0;
            margin-bottom: 2rem;
        }
        .request-card {
            border: none;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
            margin-bottom: 1rem;
            transition: transform 0.2s;
        }
        .request-card:hover {
            transform: translateY(-2px);
        }
        .priority-critical {
            border-left: 5px solid #dc3545;
        }
        .priority-urgent {
            border-left: 5px solid #fd7e14;
        }
        .priority-normal {
            border-left: 5px solid #28a745;
        }
        .status-pending {
            background-color: #fff3cd;
            color: #856404;
        }
        .status-approved {
            background-color: #d1edff;
            color: #0c5460;
        }
        .status-rejected {
            background-color: #f8d7da;
            color: #721c24;
        }
        .status-completed {
            background-color: #d4edda;
            color: #155724;
        }
        .blood-type-badge {
            font-weight: bold;
            font-size: 1.1em;
        }
        .stats-card {
            background: linear-gradient(45deg, #f8f9fa, #e9ecef);
            border-radius: 10px;
            padding: 1.5rem;
            margin-bottom: 1rem;
        }
    </style>
</head>
<body>
    <!-- Header Section -->
    <div class="header-section">
        <div class="container">
            <div class="row align-items-center">
                <div class="col-md-8">
                    <h1><i class="fas fa-network-wired me-3"></i>Network Blood Requests</h1>
                    <p class="mb-0">Monitor and manage blood requests across hospital network</p>
                </div>
                <div class="col-md-4 text-end">
                    <a href="hospitalNetworkServlet?action=viewNetwork" class="btn btn-light">
                        <i class="fas fa-arrow-left me-2"></i>Back to Network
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

        <!-- Statistics Row -->
        <div class="row mb-4">
            <div class="col-md-3">
                <div class="stats-card text-center">
                    <h3 class="text-primary">${not empty networkRequests ? networkRequests.size() : 0}</h3>
                    <p class="mb-0">Total Requests</p>
                </div>
            </div>
            <div class="col-md-3">
                <div class="stats-card text-center">
                    <h3 class="text-warning">
                        <c:set var="pendingCount" value="0"/>
                        <c:forEach var="request" items="${networkRequests}">
                            <c:if test="${request.status == 'Pending'}">
                                <c:set var="pendingCount" value="${pendingCount + 1}"/>
                            </c:if>
                        </c:forEach>
                        ${pendingCount}
                    </h3>
                    <p class="mb-0">Pending</p>
                </div>
            </div>
            <div class="col-md-3">
                <div class="stats-card text-center">
                    <h3 class="text-success">
                        <c:set var="approvedCount" value="0"/>
                        <c:forEach var="request" items="${networkRequests}">
                            <c:if test="${request.status == 'Approved'}">
                                <c:set var="approvedCount" value="${approvedCount + 1}"/>
                            </c:if>
                        </c:forEach>
                        ${approvedCount}
                    </h3>
                    <p class="mb-0">Approved</p>
                </div>
            </div>
            <div class="col-md-3">
                <div class="stats-card text-center">
                    <h3 class="text-danger">
                        <c:set var="criticalCount" value="0"/>
                        <c:forEach var="request" items="${networkRequests}">
                            <c:if test="${request.priority == 'Critical'}">
                                <c:set var="criticalCount" value="${criticalCount + 1}"/>
                            </c:if>
                        </c:forEach>
                        ${criticalCount}
                    </h3>
                    <p class="mb-0">Critical</p>
                </div>
            </div>
        </div>

        <!-- Action Buttons -->
        <div class="row mb-4">
            <div class="col-md-12">
                <div class="d-flex justify-content-between align-items-center">
                    <h3>Active Network Requests</h3>
                    <div>
                        <a href="hospitalNetworkServlet?action=sendRequest" class="btn btn-success">
                            <i class="fas fa-plus me-2"></i>New Request
                        </a>
                        <button class="btn btn-primary" onclick="refreshRequests()">
                            <i class="fas fa-sync-alt me-2"></i>Refresh
                        </button>
                    </div>
                </div>
            </div>
        </div>

        <!-- Network Requests List -->
        <div class="row">
            <div class="col-md-12">
                <c:choose>
                    <c:when test="${not empty networkRequests}">
                        <c:forEach var="request" items="${networkRequests}">
                            <div class="card request-card priority">
                                <div class="card-body">
                                    <div class="row align-items-center">
                                        <div class="col-md-2">
                                            <div class="text-center">
                                                <span class="badge bg-primary blood-type-badge">${request.bloodType}</span>
                                                <div class="mt-2">
                                                    <strong>${request.quantity}</strong>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="col-md-4">
                                            <h6 class="card-title mb-1">Request ID: ${request.id}</h6>
                                            <p class="mb-1">
                                                <i class="fas fa-hospital me-2"></i>
                                                <strong>From:</strong> ${request.fromHospital}
                                            </p>
                                            <p class="mb-0">
                                                <i class="fas fa-arrow-right me-2"></i>
                                                <strong>To:</strong> ${request.toHospital}
                                            </p>
                                        </div>
                                        <div class="col-md-2 text-center">
                                            <span class="badge 
                                                <c:choose>
                                                    <c:when test='${request.priority == "Critical"}'>bg-danger</c:when>
                                                    <c:when test='${request.priority == "Urgent"}'>bg-warning</c:when>
                                                    <c:otherwise>bg-success</c:otherwise>
                                                </c:choose>
                                            ">
                                                ${request.priority}
                                            </span>
                                        </div>
                                        <div class="col-md-2 text-center">
                                            <span class="badge status px-3 py-2">
                                                ${request.status}
                                            </span>
                                        </div>
                                        <div class="col-md-2 text-end">
                                            <div class="btn-group">
                                                <c:if test="${request.status == 'Pending'}">
                                                    <button class="btn btn-sm btn-success" onclick="approveRequest('${request.id}')">
                                                        <i class="fas fa-check"></i>
                                                    </button>
                                                    <button class="btn btn-sm btn-danger" onclick="rejectRequest('${request.id}')">
                                                        <i class="fas fa-times"></i>
                                                    </button>
                                                </c:if>
                                                <button class="btn btn-sm btn-info" onclick="viewDetails('${request.id}')">
                                                    <i class="fas fa-eye"></i>
                                                </button>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <div class="card">
                            <div class="card-body text-center py-5">
                                <i class="fas fa-inbox fa-3x text-muted mb-3"></i>
                                <h4 class="text-muted">No Network Requests Found</h4>
                                <p class="text-muted">There are currently no active blood requests in the network.</p>
                                <a href="hospitalNetworkServlet?action=sendRequest" class="btn btn-primary">
                                    <i class="fas fa-plus me-2"></i>Create New Request
                                </a>
                            </div>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <!-- Quick Actions Panel -->
        <div class="row mt-4">
            <div class="col-md-12">
                <div class="card">
                    <div class="card-header">
                        <h5 class="mb-0">Quick Actions</h5>
                    </div>
                    <div class="card-body">
                        <div class="row">
                            <div class="col-md-3">
                                <a href="hospitalNetworkServlet?action=viewNetwork" class="btn btn-outline-primary w-100 mb-2">
                                    <i class="fas fa-network-wired me-2"></i>Network Status
                                </a>
                            </div>
                            <div class="col-md-3">
                                <a href="hospitalNetworkServlet?action=sendRequest" class="btn btn-outline-success w-100 mb-2">
                                    <i class="fas fa-paper-plane me-2"></i>Send Request
                                </a>
                            </div>
                            <div class="col-md-3">
                                <button class="btn btn-outline-info w-100 mb-2" onclick="generateReport()">
                                    <i class="fas fa-chart-bar me-2"></i>Generate Report
                                </button>
                            </div>
                            <div class="col-md-3">
                                <button class="btn btn-outline-warning w-100 mb-2" onclick="exportData()">
                                    <i class="fas fa-download me-2"></i>Export Data
                                </button>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0/js/bootstrap.bundle.min.js"></script>
    
    <script>
        function approveRequest(requestId) {
            if(confirm('Are you sure you want to approve this request?')) {
                // Implement approval logic
                alert('Request ' + requestId + ' approved successfully!');
                location.reload();
            }
        }
        
        function rejectRequest(requestId) {
            if(confirm('Are you sure you want to reject this request?')) {
                // Implement rejection logic
                alert('Request ' + requestId + ' rejected.');
                location.reload();
            }
        }
        
        function viewDetails(requestId) {
            // Implement view details logic
            alert('Viewing details for request: ' + requestId);
        }
        
        function refreshRequests() {
            location.reload();
        }
        
        function generateReport() {
            alert('Generating network requests report...');
        }
        
        function exportData() {
            alert('Exporting network requests data...');
        }
    </script>
</body>
</html>