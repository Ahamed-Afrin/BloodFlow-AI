<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin - Trust Scores</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-image:url("bloo.png"); min-height: 100vh; }
        .content-card { background: rgba(255,255,255,0.95); border-radius: 15px; padding: 2rem; margin: 1rem 0; }
    </style>
</head>
<body>
    <div class="container">
        <div class="row align-items-center mb-4">
            <div class="col">
                <h1 class="text-white"><i class="fas fa-award me-2"></i>Admin - Trust Scores</h1>
            </div>
            <div class="col-auto">
                <a href="index.jsp" class="btn btn-outline-light">
                    <i class="fas fa-arrow-left me-2"></i>Back to Dashboard
                </a>
            </div>
        </div>

        <div class="content-card">
            <h3><i class="fas fa-list me-2"></i>Trust Scores Overview</h3>
            <div class="table-responsive">
                <table class="table table-striped">
                    <thead class="table-dark">
                        <tr>
                            <th>Entity Name</th>
                            <th>Trust Score</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>City General Hospital</td>
                            <td><span class="badge bg-success">95.8</span></td>
                            <td><span class="badge bg-success">Excellent</span></td>
                            <td>
                                <button class="btn btn-sm btn-info">View Details</button>
                                <button class="btn btn-sm btn-warning">Update Score</button>
                            </td>
                        </tr>
                        <tr>
                            <td>St. Mary's Medical Center</td>
                            <td><span class="badge bg-warning">78.3</span></td>
                            <td><span class="badge bg-warning">Good</span></td>
                            <td>
                                <button class="btn btn-sm btn-info">View Details</button>
                                <button class="btn btn-sm btn-warning">Update Score</button>
                            </td>
                        </tr>
                        <tr>
                            <td>Apollo Healthcare</td>
                            <td><span class="badge bg-danger">62.1</span></td>
                            <td><span class="badge bg-danger">Needs Improvement</span></td>
                            <td>
                                <button class="btn btn-sm btn-info">View Details</button>
                                <button class="btn btn-sm btn-warning">Update Score</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>