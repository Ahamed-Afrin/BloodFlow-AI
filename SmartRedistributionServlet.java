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

@WebServlet("/smartRedistributionServlet")
public class SmartRedistributionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String sourceHospital = request.getParameter("sourceHospital");
        String targetHospital = request.getParameter("targetHospital");
        String bloodType = request.getParameter("bloodType");
        String quantity = request.getParameter("quantity");
        
        switch (action != null ? action : "autoRedistribute") {
            case "autoRedistribute":
                performAutoRedistribution(request, response, bloodType);
                break;
            case "createRequest":
                createManualRequest(request, response, sourceHospital, targetHospital, bloodType, quantity);
                break;
            case "approveRequest":
                approveRedistributionRequest(request, response);
                break;
            case "viewActive":
                viewActiveTransfers(request, response);
                break;
            case "generateReport":
                generateRedistributionReport(request, response);
                break;
            default:
                showRedistributionDashboard(request, response);
                break;
        }
    }
    
    private void performAutoRedistribution(HttpServletRequest request, HttpServletResponse response, String bloodType)
            throws ServletException, IOException {
        List<Map<String, Object>> recommendations = new ArrayList<>();
        
        Map<String, Object> rec1 = new HashMap<>();
        rec1.put("id", "AR001");
        rec1.put("priority", "high");
        rec1.put("sourceHospital", "Apollo Healthcare");
        rec1.put("targetHospital", "City General");
        rec1.put("bloodType", "O-");
        rec1.put("quantity", 20);
        rec1.put("aiConfidence", 95.8);
        rec1.put("reason", "Expires in 18 hours");
        rec1.put("status", "pending");
        recommendations.add(rec1);
        
        Map<String, Object> rec2 = new HashMap<>();
        rec2.put("id", "AR002");
        rec2.put("priority", "medium");
        rec2.put("sourceHospital", "St. Mary's");
        rec2.put("targetHospital", "Apollo Healthcare");
        rec2.put("bloodType", "A+");
        rec2.put("quantity", 15);
        rec2.put("aiConfidence", 87.2);
        rec2.put("reason", "Distance: 12 km");
        rec2.put("status", "pending");
        recommendations.add(rec2);
        
        request.setAttribute("aiRecommendations", recommendations);
        request.setAttribute("message", "AI generated " + recommendations.size() + " redistribution recommendations" +
                           (bloodType != null ? " for blood type: " + bloodType : ""));
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("smart-redistribution.jsp");
        dispatcher.forward(request, response);
    }
    
    private void createManualRequest(HttpServletRequest request, HttpServletResponse response,
                                   String sourceHospital, String targetHospital, String bloodType, String quantity)
            throws ServletException, IOException {
        if (sourceHospital != null && targetHospital != null && bloodType != null && quantity != null) {
            request.setAttribute("message", "Manual redistribution request created: Transfer " + 
                               quantity + " units of " + bloodType + " from " + sourceHospital + " to " + targetHospital);
        } else {
            request.setAttribute("error", "Please fill all required fields for manual redistribution request.");
        }
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("smart-redistribution.jsp");
        dispatcher.forward(request, response);
    }
    
    private void approveRedistributionRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("message", "Redistribution request approved and initiated. Transfer will begin shortly.");
        RequestDispatcher dispatcher = request.getRequestDispatcher("smart-redistribution.jsp");
        dispatcher.forward(request, response);
    }
    
    private void viewActiveTransfers(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Map<String, Object>> activeTransfers = new ArrayList<>();
        
        Map<String, Object> transfer1 = new HashMap<>();
        transfer1.put("id", "TR001");
        transfer1.put("route", "Apollo → City");
        transfer1.put("bloodType", "O-");
        transfer1.put("quantity", 20);
        transfer1.put("status", "In Transit");
        transfer1.put("eta", "25 min");
        transfer1.put("progress", 75);
        activeTransfers.add(transfer1);
        
        Map<String, Object> transfer2 = new HashMap<>();
        transfer2.put("id", "TR002");
        transfer2.put("route", "St. Mary's → Apollo");
        transfer2.put("bloodType", "A+");
        transfer2.put("quantity", 15);
        transfer2.put("status", "Preparing");
        transfer2.put("eta", "60 min");
        transfer2.put("progress", 15);
        activeTransfers.add(transfer2);
        
        Map<String, Object> transfer3 = new HashMap<>();
        transfer3.put("id", "TR003");
        transfer3.put("route", "City → St. Mary's");
        transfer3.put("bloodType", "B+");
        transfer3.put("quantity", 8);
        transfer3.put("status", "Delivered");
        transfer3.put("eta", "-");
        transfer3.put("progress", 100);
        activeTransfers.add(transfer3);
        
        request.setAttribute("activeTransfers", activeTransfers);
        request.setAttribute("message", "Found " + activeTransfers.size() + " active transfers in the system.");
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("smart-redistribution.jsp");
        dispatcher.forward(request, response);
    }
    
    private void generateRedistributionReport(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Map<String, Object> reportData = new HashMap<>();
        reportData.put("totalTransfers", 156);
        reportData.put("successRate", 98.5);
        reportData.put("avgTransferTime", "32 minutes");
        reportData.put("wasteReduction", "40%");
        reportData.put("monthlySavings", "₹2.5L");
        
        request.setAttribute("reportData", reportData);
        request.setAttribute("message", "Redistribution report generated successfully. Key metrics updated.");
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("smart-redistribution.jsp");
        dispatcher.forward(request, response);
    }
    
    private void showRedistributionDashboard(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("smart-redistribution.jsp");
        dispatcher.forward(request, response);
    }
}
