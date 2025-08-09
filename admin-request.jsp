<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin - NGO Requests</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; }
        .content-card { background: rgba(255,255,255,0.95); border-radius: 15px; padding: 2rem; margin: 1rem 0; }
    </style>
</head>
<body>
    <div class="container">
        <div class="row align-items-center mb-4">
            <div class="col">
                <h1 class="text-white"><i class="fas fa-list me-2"></i>Admin - NGO Requests</h1>
            </div>
            <div class="col-auto">
                <a href="index.jsp" class="btn btn-outline-light">
                    <i class="fas fa-arrow-left me-2"></i>Back to Dashboard
                </a>
            </div>
        </div>

        <div class="content-card">
            <h3><i class="fas fa-list me-2"></i>NGO Requests Overview</h3>
            <div class="table-responsive">
                <table class="table table-striped">
                    <thead class="table-dark">
                        <tr>
                            <th>Request ID</th>
                            <th>NGO Name</th>
                            <th>Request Type</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>#RQ001</td>
                            <td>City General</td>
                            <td>Blood Donation</td>
                            <td><span class="badge bg-success">Approved</span></td>
                            <td>
                                <button class="btn btn-sm btn-info">View Details</button>
                                <button class="btn btn-sm btn-danger">Reject</button>
                            </td>
                        </tr>
                        <tr>
                            <td>#RQ002</td>
                            <td>St. Mary's</td>
                            <td>Blood Request</td>
                            <td><span class="badge bg-warning">Pending</span></td>
                            <td>
                                <button class="btn btn-sm btn-info">View Details</button>
                                <button class="btn btn-sm btn-success">Approve</button>
                            </td>
                        </tr>
                        <tr>
                            <td>#RQ003</td>
                            <td>Apollo Healthcare</td>
                            <td>Blood Donation</td>
                            <td><span class="badge bg-danger">Rejected</span></td>
                            <td>
                                <button class="btn btn-sm btn-info">View Details</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>