
package net.blood.jsp.jdbc.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/realTimeAlertsServlet")
public class RealTimeAlertsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String alertType = request.getParameter("alertType");
        String priority = request.getParameter("priority");
        String alertId = request.getParameter("alertId");
        
        switch (action != null ? action : "viewAlerts") {
            case "viewAlerts":
                viewAllAlerts(request, response, alertType, priority);
                break;
            case "critical":
                viewCriticalAlerts(request, response);
                break;
            case "configure":
                configureAlerts(request, response);
                break;
            case "acknowledge":
                acknowledgeAlert(request, response, alertId);
                break;
            case "sendTest":
                sendTestAlert(request, response);
                break;
            default:
                showAlertsInterface(request, response);
                break;
        }
    }
    
    private void viewAllAlerts(HttpServletRequest request, HttpServletResponse response,
                             String alertType, String priority) throws ServletException, IOException {
        List<Map<String, Object>> alerts = new ArrayList<>();
        
        Map<String, Object> alert1 = new HashMap<>();
        alert1.put("id", "ALT001");
        alert1.put("type", "shortage");
        alert1.put("priority", "critical");
        alert1.put("title", "CRITICAL SHORTAGE");
        alert1.put("message", "O- blood type critically low: Only 8 units remaining");
        alert1.put("hospital", "Apollo Hospital, Mumbai");
        alert1.put("timestamp", "2 minutes ago");
        alert1.put("status", "active");
        alerts.add(alert1);
        
        Map<String, Object> alert2 = new HashMap<>();
        alert2.put("id", "ALT002");
        alert2.put("type", "expiry");
        alert2.put("priority", "high");
        alert2.put("title", "EXPIRY WARNING");
        alert2.put("message", "25 units of A+ blood expiring in 18 hours");
        alert2.put("hospital", "City General Hospital, Delhi");
        alert2.put("timestamp", "5 minutes ago");
        alert2.put("status", "active");
        alerts.add(alert2);
        
        Map<String, Object> alert3 = new HashMap<>();
        alert3.put("id", "ALT003");
        alert3.put("type", "request");
        alert3.put("priority", "high");
        alert3.put("title", "URGENT REQUEST");
        alert3.put("message", "Emergency request for 15 units B- blood for trauma patient");
        alert3.put("hospital", "St. Mary's Medical Center");
        alert3.put("timestamp", "8 minutes ago");
        alert3.put("status", "active");
        alerts.add(alert3);
        
        Map<String, Object> alert4 = new HashMap<>();
        alert4.put("id", "ALT004");
        alert4.put("type", "system");
        alert4.put("priority", "critical");
        alert4.put("title", "SYSTEM ALERT");
        alert4.put("message", "Temperature sensor malfunction in Storage Unit B-12");
        alert4.put("hospital", "Blood Bank Central System");
        alert4.put("timestamp", "12 minutes ago");
        alert4.put("status", "active");
        alerts.add(alert4);
        
        // Filter alerts if needed
        if (alertType != null && !alertType.isEmpty()) {
            alerts.removeIf(alert -> !alert.get("type").equals(alertType));
        }
        if (priority != null && !priority.isEmpty()) {
            alerts.removeIf(alert -> !alert.get("priority").equals(priority));
        }
        
        request.setAttribute("alerts", alerts);
        request.setAttribute("alertCount", alerts.size());
        request.setAttribute("message", "Retrieved " + alerts.size() + " alerts" + 
                           (alertType != null ? " of type: " + alertType : "") +
                           (priority != null ? " with priority: " + priority : ""));
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/real-time-alert.jsp");
        dispatcher.forward(request, response);
    }
    
    private void viewCriticalAlerts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Map<String, Object>> criticalAlerts = new ArrayList<>();
        
        Map<String, Object> alert1 = new HashMap<>();
        alert1.put("id", "ALT001");
        alert1.put("type", "shortage");
        alert1.put("priority", "critical");
        alert1.put("title", "CRITICAL SHORTAGE");
        alert1.put("message", "O- blood type critically low: Only 8 units remaining");
        alert1.put("hospital", "Apollo Hospital, Mumbai");
        alert1.put("timestamp", "2 minutes ago");
        criticalAlerts.add(alert1);
        
        Map<String, Object> alert2 = new HashMap<>();
        alert2.put("id", "ALT004");
        alert2.put("type", "system");
        alert2.put("priority", "critical");
        alert2.put("title", "SYSTEM ALERT");
        alert2.put("message", "Temperature sensor malfunction in Storage Unit B-12");
        alert2.put("hospital", "Blood Bank Central System");
        alert2.put("timestamp", "12 minutes ago");
        criticalAlerts.add(alert2);
        
        request.setAttribute("alerts", criticalAlerts);
        request.setAttribute("alertType", "Critical Alerts Only");
        request.setAttribute("message", "Found " + criticalAlerts.size() + " critical alerts requiring immediate attention");
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("real-time-alerts.jsp");
        dispatcher.forward(request, response);
    }
    
    private void configureAlerts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("message", "Alert configuration updated successfully. Notification preferences saved.");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB_INF/views/real-time-alert.jsp");
        dispatcher.forward(request, response);
    }
    
    private void acknowledgeAlert(HttpServletRequest request, HttpServletResponse response, String alertId)
            throws ServletException, IOException {
        if (alertId != null && !alertId.trim().isEmpty()) {
            request.setAttribute("message", "Alert " + alertId + " acknowledged successfully.");
        } else {
            request.setAttribute("error", "Please provide a valid Alert ID to acknowledge.");
        }
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/real-time-alerts.jsp");
        dispatcher.forward(request, response);
    }
    
    private void sendTestAlert(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("message", "Test alert sent successfully to all configured channels (Email, SMS, Push).");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/real-time-alert.jsp");
        dispatcher.forward(request, response);
    }
    
    private void showAlertsInterface(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/web-INF/views/hospitaldashboard.jsp");
        dispatcher.forward(request, response);
    }
}
