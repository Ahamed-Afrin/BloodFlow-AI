<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>AI Expiry Prediction - BloodFlowAI</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/3.9.1/chart.min.js"></script>
    <style>
        body { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; }
        .content-card { background: rgba(255,255,255,0.95); border-radius: 15px; padding: 2rem; margin: 1rem 0; }
        .expiry-alert { border-left: 4px solid #e74c3c; }
        .warning-alert { border-left: 4px solid #f39c12; }
        .safe-alert { border-left: 4px solid #27ae60; }
    </style>
</head>
<body>
    <div class="container">
        <div class="row align-items-center mb-4">
            <div class="col">
                <h1 class="text-white"><i class="fas fa-brain me-2"></i>AI Expiry Prediction</h1>
            </div>
            <div class="col-auto">
                <a href="/WEB-INF/views/index.jsp" class="btn btn-outline-light">
                    <i class="fas fa-arrow-left me-2"></i>Back to Dashboard
                </a>
            </div>
        </div>

        <!-- Servlet Action Form -->
        <div class="content-card">
            <h3><i class="fas fa-cogs me-2"></i>AI Prediction Controls</h3>
            <form action="aiExpiryServlet" method="post" class="row g-3">
                <div class="col-md-4">
                    <label class="form-label">Action:</label>
                    <select name="action" class="form-select" required>
                        <option value="">Select Action</option>
                        <option value="predict">Run AI Prediction</option>
                        <option value="viewExpiring">View Expiring Stock</option>
                        <option value="generateReport">Generate Report</option>
                        <option value="updateModel">Update ML Model</option>
                    </select>
                </div>
                <div class="col-md-4">
                    <label class="form-label">Prediction Hours:</label>
                    <select name="hours" class="form-select">
                        <option value="24">24 Hours</option>
                        <option value="48">48 Hours</option>
                        <option value="72" selected>72 Hours</option>
                        <option value="168">7 Days</option>
                    </select>
                </div>
                <div class="col-md-4">
                    <label class="form-label">Blood Type Filter:</label>
                    <select name="bloodType" class="form-select">
                        <option value="">All Types</option>
                        <option value="A+">A+</option>
                        <option value="A-">A-</option>
                        <option value="B+">B+</option>
                        <option value="B-">B-</option>
                        <option value="AB+">AB+</option>
                        <option value="AB-">AB-</option>
                        <option value="O+">O+</option>
                        <option value="O-">O-</option>
                    </select>
                </div>
                <div class="col-12">
                    <button type="submit" class="btn btn-primary">
                        <i class="fas fa-brain me-2"></i>Execute AI Prediction
                    </button>
                </div>
            </form>
        </div>

        <!-- Prediction Results -->
        <div class="row">
            <div class="col-md-8">
                <div class="content-card">
                    <h4><i class="fas fa-chart-bar me-2"></i>Expiry Prediction Chart</h4>
                    <canvas id="expiryChart" height="400"></canvas>
                </div>
            </div>
            <div class="col-md-4">
                <div class="content-card">
                    <h4><i class="fas fa-exclamation-triangle me-2"></i>Critical Alerts</h4>
                    <div class="alert alert-danger expiry-alert">
                        <strong>Critical (24h):</strong><br>
                        O- : 15 units<br>
                        AB+ : 8 units
                    </div>
                    <div class="alert alert-warning warning-alert">
                        <strong>Warning (48h):</strong><br>
                        A+ : 25 units<br>
                        B- : 12 units
                    </div>
                    <div class="alert alert-success safe-alert">
                        <strong>Safe (72h+):</strong><br>
                        O+ : 145 units<br>
                        A- : 67 units
                    </div>
                </div>
            </div>
        </div>

        <!-- Detailed Predictions Table -->
        <div class="content-card">
            <h4><i class="fas fa-table me-2"></i>Detailed Expiry Predictions</h4>
            <div class="table-responsive">
                <table class="table table-striped">
                    <thead class="table-dark">
                        <tr>
                            <th>Hospital Pair</th>
                            <th>Compatibility Score</th>
                            <th>Geographic Distance</th>
                            <th>Historical Success</th>
                            <th>Recommendation</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>City General ↔ St. Mary's</td>
                            <td><span class="badge bg-success">92%</span></td>
                            <td>12.5 km</td>
                            <td>95% (127/134)</td>
                            <td><i class="fas fa-thumbs-up text-success me-2"></i>Strengthen Partnership</td>
                            <td><button class="btn btn-sm btn-success">Approve</button></td>
                        </tr>
                        <tr>
                            <td>Apollo ↔ City General</td>
                            <td><span class="badge bg-warning">76%</span></td>
                            <td>8.2 km</td>
                            <td>68% (34/50)</td>
                            <td><i class="fas fa-exclamation-triangle text-warning me-2"></i>Monitor Closely</td>
                            <td><button class="btn btn-sm btn-warning">Review</button></td>
                        </tr>
                        <tr>
                            <td>St. Mary's ↔ Apollo</td>
                            <td><span class="badge bg-danger">58%</span></td>
                            <td>15.8 km</td>
                            <td>45% (18/40)</td>
                            <td><i class="fas fa-times text-danger me-2"></i>Consider Alternatives</td>
                            <td><button class="btn btn-sm btn-danger">Restrict</button></td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <script>
        // Initialize Chart
        const ctx = document.getElementById('expiryChart').getContext('2d');
        new Chart(ctx, {
            type: 'bar',
            data: {
                labels: ['O-', 'O+', 'A-', 'A+', 'B-', 'B+', 'AB-', 'AB+'],
                datasets: [{
                    label: '24h Expiry',
                    data: [15, 2, 8, 5, 12, 6, 3, 8],
                    backgroundColor: 'rgba(231, 76, 60, 0.8)'
                }, {
                    label: '48h Expiry',
                    data: [12, 8, 15, 25, 8, 18, 5, 12],
                    backgroundColor: 'rgba(243, 156, 18, 0.8)'
                }, {
                    label: '72h Expiry',
                    data: [8, 15, 22, 18, 14, 25, 8, 16],
                    backgroundColor: 'rgba(52, 152, 219, 0.8)'
                }]
            },
            options: {
                responsive: true,
                scales: {
                    y: { beginAtZero: true }
                }
            }
        });
    </script>
</body>
</html>