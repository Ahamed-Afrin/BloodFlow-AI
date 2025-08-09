<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Forecast - Blood Stock</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        body {
            background-image: url('images/bloo.jpg'); 
            background-size: cover; 
            background-position: center;
            min-height: 100vh;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            color: white; 
        }

        .content-card {
            background: rgba(255, 255, 255, 0.9); 
            border-radius: 15px;
            padding: 2rem;
            margin: 1rem 0;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="row align-items-center mb-4">
            <div class="col">
                <h1><i class="fas fa-chart-line me-2"></i>Forecast - Blood Stock</h1>
            </div>
            <div class="col-auto">
                <a href="index.jsp" class="btn btn-outline-light">
                    <i class="fas fa-arrow-left me-2"></i>Back to Dashboard
                </a>
            </div>
        </div>

        <div class="content-card">
            <h3><i class="fas fa-list me-2"></i>Forecast Overview</h3>
            <div class="table-responsive">
                <table class="table table-striped">
                    <thead class="table-dark">
                        <tr>
                            <th>Blood Type</th>
                            <th>Current Stock</th>
                            <th>Forecasted Demand (Next 30 Days)</th>
                            <th>Forecasted Stock Level</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>A+</td>
                            <td><span class="badge bg-success">50</span></td>
                            <td><span class="badge bg-warning">30</span></td>
                            <td><span class="badge bg-danger">20</span></td>
                        </tr>
                        <tr>
                            <td>B+</td>
                            <td><span class="badge bg-success">40</span></td>
                            <td><span class="badge bg-warning">25</span></td>
                            <td><span class="badge bg-danger">15</span></td>
                        </tr>
                        <tr>
                            <td>O+</td>
                            <td><span class="badge bg-success">60</span></td>
                            <td><span class="badge bg-warning">35</span></td>
                            <td><span class="badge bg-danger">25</span></td>
                        </tr>
                        <tr>
                            <td>AB+</td>
                            <td><span class="badge bg-success">30</span></td>
                            <td><span class="badge bg-warning">20</span></td>
                            <td><span class="badge bg-danger">10</span></td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>