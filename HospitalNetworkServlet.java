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

@WebServlet("/hospitalNetworkServlet")
public class HospitalNetworkServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String hospitalId = request.getParameter("hospitalId");
        String bloodType = request.getParameter("bloodType");
        String quantity = request.getParameter("quantity");
        
        switch (action != null ? action : "viewNetwork") {
            case "viewNetwork":
                viewNetworkStatus(request, response);
                break;
            case "addHospital":
                addHospital(request, response, hospitalId);
                break;
            case "removeHospital":
                removeHospital(request, response, hospitalId);
                break;
            case "sendRequest":
                sendBloodRequest(request, response, hospitalId, bloodType, quantity);
                break;
            case "viewRequests":
                viewNetworkRequests(request, response);
                break;
            default:
                showNetworkDashboard(request, response);
                break;
        }
    }
    
    private void viewNetworkStatus(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Map<String, Object>> hospitals = new ArrayList<>();
        
        Map<String, Object> hospital1 = new HashMap<>();
        hospital1.put("id", "H001");
        hospital1.put("name", "City General Hospital");
        hospital1.put("location", "Mumbai, Maharashtra");
        hospital1.put("status", "online");
        hospital1.put("lastSync", "2 min ago");
        hospitals.add(hospital1);
        
        Map<String, Object> hospital2 = new HashMap<>();
        hospital2.put("id", "H002");
        hospital2.put("name", "St. Mary's Medical Center");
        hospital2.put("location", "Delhi, NCR");
        hospital2.put("status", "online");
        hospital2.put("lastSync", "5 min ago");
        hospitals.add(hospital2);
        
        Map<String, Object> hospital3 = new HashMap<>();
        hospital3.put("id", "H003");
        hospital3.put("name", "Apollo Healthcare");
        hospital3.put("location", "Bangalore, Karnataka");
        hospital3.put("status", "offline");
        hospital3.put("lastSync", "25 min ago");
        hospitals.add(hospital3);
        
        request.setAttribute("connectedHospitals", hospitals);
        request.setAttribute("message", "Network status updated. " + hospitals.size() + " hospitals in network.");
        
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/index.jsp");
        dispatcher.forward(request, response);
    }
    
    private void addHospital(HttpServletRequest request, HttpServletResponse response, String hospitalId)
            throws ServletException, IOException {
        if (hospitalId != null && !hospitalId.trim().isEmpty()) {
            request.setAttribute("message", "Hospital " + hospitalId + " added to network successfully.");
        } else {
            request.setAttribute("error", "Please provide a valid Hospital ID.");
        }
        
        // Redirect to hospital management page
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/hospitalregister.jsp");
        dispatcher.forward(request, response);
    }
    
    private void removeHospital(HttpServletRequest request, HttpServletResponse response, String hospitalId)
            throws ServletException, IOException {
        if (hospitalId != null && !hospitalId.trim().isEmpty()) {
            request.setAttribute("message", "Hospital " + hospitalId + " removed from network.");
        } else {
            request.setAttribute("error", "Please provide a valid Hospital ID.");
        }
        
        // Redirect to hospital management page
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/hospitalregister.jsp");
        dispatcher.forward(request, response);
    }
    
    private void sendBloodRequest(HttpServletRequest request, HttpServletResponse response,
                                String hospitalId, String bloodType, String quantity)
            throws ServletException, IOException {
        if (hospitalId != null && bloodType != null && quantity != null) {
            request.setAttribute("message", "Blood request sent successfully: " + 
                               quantity + " units of " + bloodType + " to hospital " + hospitalId);
        } else {
            request.setAttribute("error", "Please fill all required fields for blood request.");
        }
        
        // Redirect to blood request page
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/bloodRequest.jsp");
        dispatcher.forward(request, response);
    }
    
    private void viewNetworkRequests(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Map<String, Object>> requests = new ArrayList<>();
        
        Map<String, Object> req1 = new HashMap<>();
        req1.put("id", "NR001");
        req1.put("fromHospital", "City General");
        req1.put("toHospital", "St. Mary's");
        req1.put("bloodType", "O-");
        req1.put("quantity", "15 units");
        req1.put("priority", "Critical");
        req1.put("status", "Pending");
        requests.add(req1);
        
        Map<String, Object> req2 = new HashMap<>();
        req2.put("id", "NR002");
        req2.put("fromHospital", "Apollo Healthcare");
        req2.put("toHospital", "City General");
        req2.put("bloodType", "A+");
        req2.put("quantity", "8 units");
        req2.put("priority", "Normal");
        req2.put("status", "Approved");
        requests.add(req2);
        
        request.setAttribute("networkRequests", requests);
        request.setAttribute("message", "Found " + requests.size() + " active network requests.");
        
        // Redirect to network requests view page
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/networkRequests.jsp");
        dispatcher.forward(request, response);
    }
    
    private void showNetworkDashboard(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect to main network dashboard
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/hospitaldashboard.jsp");
        dispatcher.forward(request, response);
    }
}