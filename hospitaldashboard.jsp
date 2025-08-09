<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>BloodFlow AI - Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/chart.js@3.9.1/dist/chart.min.css" rel="stylesheet">
    <style>
        
        .dashboard-card {
            border: none;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
            transition: transform 0.2s;
        }
        .dashboard-card:hover {
            transform: translateY(-5px);
        }
        .blood-type-card {
            background: linear-gradient(135deg, #ff6b6b, #ee5a52);
            color: black;
        }
        .alert-card {
            background: linear-gradient(135deg, #feca57, #ff9ff3);
            color:black;
        }
        .forecast-card {
            background: linear-gradient(135deg, #48cae4, #0077b6);
            color: black;
        }
        .trust-card {
            background: linear-gradient(135deg, #06ffa5, #00d4aa);
            color: black;
        }
        .sidebar {
            background: linear-gradient(180deg, #6e1212 0%, #764ba2 100%);
            min-height: 100vh;
        }
        .nav-link {
            color:rgba(249, 245, 245, 0.8) !important;
            transition: all 0.3s;
        }
        .nav-link:hover, .nav-link.active {
            color: rgb(241, 235, 235) !important;
            background-color: rgba(255, 255, 255, 0.1);
            border-radius: 8px;
        }
        .main-content {
            background-image: url("bloo.jpg");
            background-size:cover;
            min-height: 100vh;
            background-attachment: fixed;
            position: relative;
            z-index: 1;

        }
        .main-content::before{
            content: '';
            position: absolute;
            top: 0; left: 0; right: 0; bottom: 0;
            background-color: rgba(255, 255, 255, 0.244); 
            z-index: -1;
        }
        .chart-container {
            position: relative;
            height: 300px;
        }
    </style>
</head>
<body>
    <div class="container-fluid">
        <div class="row">
        
            <nav class="col-md-3 col-lg-2 d-md-block sidebar collapse">
                <div class="position-sticky pt-3">
                    <div class="text-center mb-4">
                        <h4 class="text-white"><i class="fas fa-heartbeat"></i> BloodFlow AI</h4>
                        <small class="text-white-50">Welcome, ${hospital.name}</small>
                    </div>
                    
                    <ul class="nav flex-column">
                        <li class="nav-item">
                            <a class="nav-link active" href="dashboard">
                                <i class="fas fa-tachometer-alt"></i> Dashboard
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="blood-stock">
                                <i class="fas fa-tint"></i> Blood Stock
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="alerts">
                                <i class="fas fa-exclamation-triangle"></i> Alerts
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="forecast">
                                <i class="fas fa-chart-line"></i> AI Forecast
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="redistribution">
                                <i class="fas fa-exchange-alt"></i> Redistribution
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="profile">
                                <i class="fas fa-user"></i> Profile
                            </a>
                        </li>
                        <li class="nav-item mt-3">
                            <a class="nav-link text-warning" href="logout">
                                <i class="fas fa-sign-out-alt"></i> Logout
                            </a>
                        </li>
                    </ul>
                </div>
            </nav>

            
            <main class="col-md-9 ms-sm-auto col-lg-10 px-md-4 main-content">
                <div class="d-flex justify-content-between flex-wrap flex-md-nowrap align-items-center pt-3 pb-2 mb-3 border-bottom">
                    <h1 class="h2">Dashboard</h1>
                    <div class="btn-toolbar mb-2 mb-md-0">
                        <div class="btn-group me-2">
                            <button type="button" class="btn btn-sm btn-outline-secondary">
                                <i class="fas fa-download"></i> Export
                            </button>
                        </div>
                        <button type="button" class="btn btn-sm btn-primary">
                            <i class="fas fa-plus"></i> Quick Alert
                        </button>
                    </div>
                </div>

    
                <div class="row mb-4">
                    <div class="col-xl-3 col-md-6 mb-4">
                        <div class="card dashboard-card blood-type-card">
                            <div class="card-body">
                                <div class="row no-gutters align-items-center">
                                    <div class="col mr-2">
                                        <div class="text-xs font-weight-bold text-uppercase mb-1">
                                            Total Blood Units
                                        </div>
                                        <div class="h5 mb-0 font-weight-bold">245</div>
                                    </div>
                                    <div class="col-auto">
                                        <i class="fas fa-tint fa-2x"></i>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="col-xl-3 col-md-6 mb-4">
                        <div class="card dashboard-card alert-card">
                            <div class="card-body">
                                <div class="row no-gutters align-items-center">
                                    <div class="col mr-2">
                                        <div class="text-xs font-weight-bold text-uppercase mb-1">
                                            Active Alerts
                                        </div>
                                        <div class="h5 mb-0 font-weight-bold">3</div>
                                    </div>
                                    <div class="col-auto">
                                        <i class="fas fa-exclamation-triangle fa-2x"></i>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="col-xl-3 col-md-6 mb-4">
                        <div class="card dashboard-card forecast-card">
                            <div class="card-body">
                                <div class="row no-gutters align-items-center">
                                    <div class="col mr-2">
                                        <div class="text-xs font-weight-bold text-uppercase mb-1">
                                            AI Predictions
                                        </div>
                                        <div class="h5 mb-0 font-weight-bold">12</div>
                                    </div>
                                    <div class="col-auto">
                                        <i class="fas fa-brain fa-2x"></i>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="col-xl-3 col-md-6 mb-4">
                        <div class="card dashboard-card trust-card">
                            <div class="card-body">
                                <div class="row no-gutters align-items-center">
                                    <div class="col mr-2">
                                        <div class="text-xs font-weight-bold text-uppercase mb-1">
                                            Trust Score
                                        </div>
                                        <div class="h5 mb-0 font-weight-bold">
                                            <fmt:formatNumber value="${hospital.trustScore}" pattern="#.##"/>
                                        </div>
                                    </div>
                                    <div class="col-auto">
                                        <i class="fas fa-star fa-2x"></i>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>


                <div class="row mb-4">
                    <div class="col-lg-8">
                        <div class="card dashboard-card">
                            <div class="card-header">
                                <h6 class="m-0 font-weight-bold text-primary">Blood Stock Levels</h6>
                            </div>
                            <div class="card-body">
                                <div class="chart-container">
                                    <canvas id="bloodStockChart"></canvas>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="col-lg-4">
                        <div class="card dashboard-card">
                            <div class="card-header">
                                <h6 class="m-0 font-weight-bold text-primary">Blood Type Distribution</h6>
                            </div>
                            <div class="card-body">
                                <div class="chart-container">
                                    <canvas id="bloodTypeChart"></canvas>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                
                <div class="row">
                    <div class="col-lg-6">
                        <div class="card dashboard-card">
                            <div class="card-header">
                                <h6 class="m-0 font-weight-bold text-primary">Recent Alerts</h6>
                            </div>
                            <div class="card-body">
                                <div class="list-group list-group-flush">
                                    <div class="list-group-item d-flex justify-content-between align-items-center">
                                        <div>
                                            <h6 class="mb-1">O+ Blood Critically Low</h6>
                                            <small class="text-muted">2 hours ago</small>
                                        </div>
                                        <span class="badge bg-danger rounded-pill">Critical</span>
                                    </div>
                                    <div class="list-group-item d-flex justify-content-between align-items-center">
                                        <div>
                                            <h6 class="mb-1">A- Blood Expiring Soon</h6>
                                            <small class="text-muted">5 hours ago</small>
                                        </div>
                                        <span class="badge bg-warning rounded-pill">Warning</span>
                                    </div>
                                    <div class="list-group-item d-flex justify-content-between align-items-center">
                                        <div>
                                            <h6 class="mb-1">New Blood Donation Received</h6>
                                            <small class="text-muted">1 day ago</small>
                                        </div>
                                        <span class="badge bg-success rounded-pill">Info</span>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="col-lg-6">
                        <div class="card dashboard-card">
                            <div class="card-header">
                                <h6 class="m-0 font-weight-bold text-primary">AI Recommendations</h6>
                            </div>
                            <div class="card-body">
                                <div class="list-group list-group-flush">
                                    <div class="list-group-item">
                                        <div class="d-flex align-items-center">
                                            <i class="fas fa-lightbulb text-warning me-3"></i>
                                            <div>
                                                <h6 class="mb-1">Increase O+ Stock</h6>
                                                <small class="text-muted">Predicted 30% increase in demand next week</small>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="list-group-item">
                                        <div class="d-flex align-items-center">
                                            <i class="fas fa-exchange-alt text-info me-3"></i>
                                            <div>
                                                <h6 class="mb-1">Redistribute AB+ Units</h6>
                                                <small class="text-muted">City General Hospital needs AB+ urgently</small>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="list-group-item">
                                        <div class="d-flex align-items-center">
                                            <i class="fas fa-calendar-alt text-success me-3"></i>
                                            <div>
                                                <h6 class="mb-1">Schedule Blood Drive</h6>
                                                <small class="text-muted">Optimal time for collection campaign</small>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </main>
        </div>
    </div>

    <!-- Scripts -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/chart.js@3.9.1/dist/chart.min.js"></script>
    
    <script>
        // Blood Stock Chart
        const stockCtx = document.getElementById('bloodStockChart').getContext('2d');
        const stockChart = new Chart(stockCtx, {
            type: 'bar',
            data: {
                labels: ['O+', 'O-', 'A+', 'A-', 'B+', 'B-', 'AB+', 'AB-'],
                datasets: [{
                    label: 'Current Stock',
                    data: [45, 12, 38, 8, 25, 6, 15, 4],
                    backgroundColor: [
                        'rgba(255, 99, 132, 0.8)',
                        'rgba(54, 162, 235, 0.8)',
                        'rgba(255, 205, 86, 0.8)',
                        'rgba(75, 192, 192, 0.8)',
                        'rgba(153, 102, 255, 0.8)',
                        'rgba(255, 159, 64, 0.8)',
                        'rgba(199, 199, 199, 0.8)',
                        'rgba(83, 102, 255, 0.8)'
                    ],
                    borderColor: [
                        'rgba(255, 99, 132, 1)',
                        'rgba(54, 162, 235, 1)',
                        'rgba(255, 205, 86, 1)',
                        'rgba(75, 192, 192, 1)',
                        'rgba(153, 102, 255, 1)',
                        'rgba(255, 159, 64, 1)',
                        'rgba(199, 199, 199, 1)',
                        'rgba(83, 102, 255, 1)'
                    ],
                    borderWidth: 1
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                scales: {
                    y: {
                        beginAtZero: true
                    }
                },
                plugins: {
                    legend: {
                        display: false
                    }
                }
            }
        });
        const typeCtx = document.getElementById('bloodTypeChart').getContext('2d');
        const typeChart = new Chart(typeCtx, {
            type: 'doughnut',
            data: {
                labels: ['O+', 'A+', 'B+', 'O-', 'A-', 'B-', 'AB+', 'AB-'],
                datasets: [{
                    data: [45, 38, 25, 12, 8, 6, 15, 4],
                    backgroundColor: [
                        '#FF6384',
                        '#36A2EB',
                        '#FFCE56',
                        '#4BC0C0',
                        '#9966FF',
                        '#FF9F40',
                        '#FF6384',
                        '#C9CBCF'
                    ]
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: {
                        position: 'bottom'
                    }
                }
            }
        });
        setInterval(function() {
            console.log('Refreshing dashboard data...');
        }, 30000);
        document.addEventListener('DOMContentLoaded', function() {
            const quickAlertBtn = document.querySelector('.btn-primary');
            if (quickAlertBtn) {
                quickAlertBtn.addEventListener('click', function() {
                    window.location.href = 'alerts/new';
                });
            }
        });
    </script>
</body>
</html>