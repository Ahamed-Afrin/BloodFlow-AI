<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Real-Time Blood Inventory Alerts</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            color: #333;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }

        .header {
            background: rgba(255, 255, 255, 0.95);
            padding: 20px;
            border-radius: 15px;
            box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
            margin-bottom: 20px;
            backdrop-filter: blur(10px);
        }

        .header h1 {
            color: #2c3e50;
            text-align: center;
            margin-bottom: 10px;
            font-size: 2.5em;
        }

        .return-button {
            display: block;
            margin: 10px auto;
            padding: 10px 20px;
            background: #3498db;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 1em;
            text-align: center;
            transition: background 0.3s;
        }

        .return-button:hover {
            background: #2980b9;
        }

        .status-bar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            background: #34495e;
            color: white;
            padding: 15px;
            border-radius: 10px;
            margin-bottom: 20px;
        }

        .status-item {
            display: flex;
            align-items: center;
            gap: 10px;
        }

        .connection-status {
            padding: 5px 15px;
            border-radius: 20px;
            font-weight: bold;
        }

        .connected {
            background: #27ae60;
            animation: pulse 2s infinite;
        }

        .disconnected {
            background: #e74c3c;
        }

        @keyframes pulse {
            0% { opacity: 1; }
            50% { opacity: 0.7; }
            100% { opacity: 1; }
        }

        .alert-sections {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
            gap: 20px;
            margin-bottom: 20px;
        }

        .alert-section {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 15px;
            padding: 20px;
            box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
            backdrop-filter: blur(10px);
        }

        .section-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 15px;
            padding-bottom: 10px;
            border-bottom: 2px solid #ecf0f1;
        }

        .section-title {
            font-size: 1.4em;
            font-weight: bold;
            color: #2c3e50;
        }

        .alert-count {
            background: #e74c3c;
            color: white;
            padding: 5px 12px;
            border-radius: 20px;
            font-size: 0.9em;
            font-weight: bold;
            min-width: 30px;
            text-align: center;
        }

        .alert-list {
            max-height: 300px;
            overflow-y: auto;
        }

        .alert-item {
            background: #f8f9fa;
            border-left: 4px solid #3498db;
            padding: 15px;
            margin-bottom: 10px;
            border-radius: 8px;
            transition: all 0.3s ease;
            cursor: pointer;
        }

        .alert-item:hover {
            transform: translateX(5px);
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
        }

        .alert-item.critical {
            border-left-color: #e74c3c;
            background: #fff5f5;
            animation: blink 1s infinite alternate;
        }

        .alert-item.high {
            border-left-color: #f39c12;
            background: #fff9f5;
        }

        .alert-item.medium {
            border-left-color: #f1c40f;
            background: #fffef5;
        }

        .alert-item.low {
            border-left-color: #27ae60;
            background: #f5fff5;
        }

        @keyframes blink {
            0% { opacity: 1; }
            100% { opacity: 0.7; }
        }

        .alert-header {
            display: flex;
            justify-content: between;
            align-items: center;
            margin-bottom: 8px;
        }

        .alert-title {
            font-weight: bold;
            font-size: 1.1em;
            color: #2c3e50;
        }

        .alert-time {
            font-size: 0.85em;
            color: #7f8c8d;
            margin-left: auto;
        }

        .alert-message {
            color: #34495e;
            line-height: 1.4;
            margin-bottom: 8px;
        }

        .alert-details {
            display: flex;
            gap: 15px;
            font-size: 0.9em;
            color: #7f8c8d;
        }

        .priority-badge {
            padding: 3px 8px;
            border-radius: 12px;
            font-size: 0.8em;
            font-weight: bold;
            text-transform: uppercase;
        }

        .priority-critical {
            background: #e74c3c;
            color: white;
        }

        .priority-high {
            background: #f39c12;
            color: white;
        }

        .priority-medium {
            background: #f1c40f;
            color: #2c3e50;
        }

        .priority-low {
            background: #27ae60;
            color: white;
        }

        .action-buttons {
            display: flex;
            gap: 10px;
            margin-top: 10px;
        }

        .btn {
            padding: 8px 15px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 0.9em;
            transition: all 0.3s ease;
        }

        .btn-primary {
            background: #3498db;
            color: white;
        }

        .btn-success {
            background: #27ae60;
            color: white;
        }

        .btn-danger {
            background: #e74c3c;
            color: white;
        }

        .btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        }

        .notification-sound {
            position: fixed;
            top: 20px;
            right: 20px;
            background: #34495e;
            color: white;
            padding: 10px 20px;
            border-radius: 25px;
            cursor: pointer;
            z-index: 1000;
        }

        .sound-on {
            background: #27ae60;
        }

        .loading {
            text-align: center;
            padding: 20px;
            color: #7f8c8d;
        }

        .no-alerts {
            text-align: center;
            color: #95a5a6;
            font-style: italic;
            padding: 20px;
        }

        /* Mobile responsiveness */
        @media (max-width: 768px) {
            .container {
                padding: 10px;
            }
            
            .header h1 {
                font-size: 2em;
            }
            
            .status-bar {
                flex-direction: column;
                gap: 10px;
            }
            
            .alert-sections {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <!-- Header -->
        <div class="header">
            <h1><i class="fas fa-heartbeat"></i> Blood Inventory Alert System</h1>
            <button class="return-button" onclick="window.location.href='/BloodFlowAI/index'">Return to Dashboard</button>
            <div class="status-bar">
                <div class="status-item">
                    <i class="fas fa-signal"></i>
                    <span>Connection:</span>
                    <span id="connectionStatus" class="connection-status connected">Connected</span>
                </div>
                <div class="status-item">
                    <i class="fas fa-clock"></i>
                    <span>Last Update:</span>
                    <span id="lastUpdate"><%= new SimpleDateFormat("MMM dd, yyyy HH:mm:ss").format(new Date()) %></span>
                </div>
                <div class="status-item">
                    <i class="fas fa-hospital"></i>
                    <span>Active Hospitals:</span>
                    <span id="activeHospitals">12</span>
                </div>
            </div>
        </div>

        <!-- Notification Sound Toggle -->
        <div class="notification-sound sound-on" id="soundToggle" onclick="toggleSound()">
            <i class="fas fa-volume-up" id="soundIcon"></i>
            <span id="soundText">Sound ON</span>
        </div>

        <!-- Alert Sections -->
        <div class="alert-sections">
            <!-- Critical Alerts -->
            <div class="alert-section">
                <div class="section-header">
                    <div class="section-title">
                        <i class="fas fa-exclamation-triangle" style="color: #e74c3c;"></i>
                        Critical Alerts
                    </div>
                    <div class="alert-count" id="criticalCount">3</div>
                </div>
                <div class="alert-list" id="criticalAlerts">
                    <div class="alert-item critical">
                        <div class="alert-header">
                            <div class="alert-title">Emergency Blood Request</div>
                            <div class="alert-time">2 min ago</div>
                        </div>
                        <div class="alert-message">
                            Apollo Hospital requires 4 units of O- blood for emergency surgery
                        </div>
                        <div class="alert-details">
                            <span><i class="fas fa-map-marker-alt"></i> 2.3 km away</span>
                            <span class="priority-badge priority-critical">Critical</span>
                        </div>
                        <div class="action-buttons">
                            <button class="btn btn-success" onclick="approveTransfer('TR001')">
                                <i class="fas fa-check"></i> Approve
                            </button>
                            <button class="btn btn-primary" onclick="viewDetails('TR001')">
                                <i class="fas fa-eye"></i> Details
                            </button>
                        </div>
                    </div>

                    <div class="alert-item critical">
                        <div class="alert-header">
                            <div class="alert-title">Low Blood Stock Alert</div>
                            <div class="alert-time">5 min ago</div>
                        </div>
                        <div class="alert-message">
                            City General Hospital: AB+ blood stock below critical level (2 units remaining)
                        </div>
                        <div class="alert-details">
                            <span><i class="fas fa-tint"></i> AB+ Type</span>
                            <span class="priority-badge priority-critical">Critical</span>
                        </div>
                        <div class="action-buttons">
                            <button class="btn btn-primary" onclick="findNearbyStock('AB+')">
                                <i class="fas fa-search"></i> Find Stock
                            </button>
                            <button class="btn btn-success" onclick="requestTransfer('AB+')">
                                <i class="fas fa-truck"></i> Request Transfer
                            </button>
                        </div>
                    </div>
                </div>
            </div>

            <!-- High Priority Alerts -->
            <div class="alert-section">
                <div class="section-header">
                    <div class="section-title">
                        <i class="fas fa-exclamation" style="color: #f39c12;"></i>
                        High Priority
                    </div>
                    <div class="alert-count" id="highCount" style="background: #f39c12;">2</div>
                </div>
                <div class="alert-list" id="highAlerts">
                    <div class="alert-item high">
                        <div class="alert-header">
                            <div class="alert-title">Transfer In Progress</div>
                            <div class="alert-time">15 min ago</div>
                        </div>
                        <div class="alert-message">
                            3 units of A+ blood en route from Central Blood Bank to Metro Hospital
                        </div>
                        <div class="alert-details">
                            <span><i class="fas fa-truck"></i> ETA: 25 minutes</span>
                            <span class="priority-badge priority-high">High</span>
                        </div>
                        <div class="action-buttons">
                            <button class="btn btn-primary" onclick="trackTransfer('TR002')">
                                <i class="fas fa-map"></i> Track
                            </button>
                        </div>
                    </div>

                    <div class="alert-item high">
                        <div class="alert-header">
                            <div class="alert-title">NGO Donation Camp</div>
                            <div class="alert-time">1 hour ago</div>
                        </div>
                        <div class="alert-message">
                            Red Cross collected 25 units today - coordination needed for distribution
                        </div>
                        <div class="alert-details">
                            <span><i class="fas fa-hands-helping"></i> 25 units</span>
                            <span class="priority-badge priority-high">High</span>
                        </div>
                        <div class="action-buttons">
                            <button class="btn btn-success" onclick="coordinateDistribution('NGO001')">
                                <i class="fas fa-route"></i> Coordinate
                            </button>
                        </div>
                    </div>
                </div>
            </div>

            <!-- System Notifications -->
            <div class="alert-section">
                <div class="section-header">
                    <div class="section-title">
                        <i class="fas fa-info-circle" style="color: #3498db;"></i>
                        System Notifications
                    </div>
                    <div class="alert-count" id="systemCount" style="background: #3498db;">4</div>
                </div>
                <div class="alert-list" id="systemAlerts">
                    <div class="alert-item medium">
                        <div class="alert-header">
                            <div class="alert-title">Expiry Warning</div>
                            <div class="alert-time">30 min ago</div>
                        </div>
                        <div class="alert-message">
                            6 units of B- blood will expire in 3 days at Mercy Hospital
                        </div>
                        <div class="alert-details">
                            <span><i class="fas fa-calendar-times"></i> Expires: Dec 15</span>
                            <span class="priority-badge priority-medium">Medium</span>
                        </div>
                        <div class="action-buttons">
                            <button class="btn btn-primary" onclick="findRecipients('B-')">
                                <i class="fas fa-search"></i> Find Recipients
                            </button>
                        </div>
                    </div>

                    <div class="alert-item low">
                        <div class="alert-header">
                            <div class="alert-title">New Hospital Registration</div>
                            <div class="alert-time">2 hours ago</div>
                        </div>
                        <div class="alert-message">
                            St. Mary's Hospital has registered and requires verification
                        </div>
                        <div class="alert-details">
                            <span><i class="fas fa-hospital-alt"></i> Pending Verification</span>
                            <span class="priority-badge priority-low">Low</span>
                        </div>
                        <div class="action-buttons">
                            <button class="btn btn-success" onclick="verifyHospital('H001')">
                                <i class="fas fa-check-circle"></i> Verify
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Audio element for notifications -->
    <audio id="notificationSound" preload="auto">
       