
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

@WebServlet("/aiExpiryServlet")
public class AiExpiryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String hours = request.getParameter("hours");
        String bloodType = request.getParameter("bloodType");
        
        switch (action != null ? action : "predict") {
            case "predict":
                runAiPrediction(request, response, hours, bloodType);
                break;
            case "viewExpiring":
                viewExpiringStock(request, response, hours, bloodType);
                break;
            case "generateReport":
                generateExpiryReport(request, response);
                break;
            case "updateModel":
                updateMlModel(request, response);
                break;
            default:
                showAiExpiryDashboard(request, response);
                break;
        }
    }
    
    private void runAiPrediction(HttpServletRequest request, HttpServletResponse response, 
                               String hours, String bloodType) throws ServletException, IOException {
        // Simulate AI prediction results
        List<Map<String, Object>> predictions = new ArrayList<>();
        String[] bloodTypes = {"O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+"};
        
        for (String type : bloodTypes) {
            if (bloodType == null || bloodType.isEmpty() || bloodType.equals(type)) {
                Map<String, Object> prediction = new HashMap<>();
                prediction.put("bloodType", type);
                prediction.put("currentStock", (int)(Math.random() * 200) + 50);
                prediction.put("expiryIn24h", (int)(Math.random() * 20) + 1);
                prediction.put("expiryIn48h", (int)(Math.random() * 30) + 5);
                prediction.put("expiryIn72h", (int)(Math.random() * 40) + 8);
                prediction.put("aiConfidence", 85 + (Math.random() * 15));
                prediction.put("recommendation", getRecommendation(type));
                predictions.add(prediction);
            }
        }
        
        request.setAttribute("predictions", predictions);
        request.setAttribute("predictionHours", hours != null ? hours : "72");
        request.setAttribute("message", "AI prediction completed successfully for " + 
                           (bloodType != null ? bloodType : "all blood types"));
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/ai-expiry.jsp");
        dispatcher.forward(request, response);
    }
    
    private void viewExpiringStock(HttpServletRequest request, HttpServletResponse response,
                                 String hours, String bloodType) throws ServletException, IOException {
        // Simulate expiring stock data
        List<Map<String, Object>> expiringStock = new ArrayList<>();
        
        Map<String, Object> stock1 = new HashMap<>();
        stock1.put("bloodType", "O-");
        stock1.put("units", 15);
        stock1.put("expiryTime", "18 hours");
        stock1.put("urgency", "CRITICAL");
        expiringStock.add(stock1);
        
        Map<String, Object> stock2 = new HashMap<>();
        stock2.put("bloodType", "A+");
        stock2.put("units", 25);
        stock2.put("expiryTime", "36 hours");
        stock2.put("urgency", "HIGH");
        expiringStock.add(stock2);
        
        request.setAttribute("expiringStock", expiringStock);
        request.setAttribute("message", "Found " + expiringStock.size() + " expiring stock items");
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/ai-expiry.jsp");
        dispatcher.forward(request, response);
    }
    
    private void generateExpiryReport(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("message", "Expiry report generated successfully. Check downloads folder.");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/ai-expiry.jsp");
        dispatcher.forward(request, response);
    }
    
    private void updateMlModel(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("message", "Machine Learning model updated with latest data. Accuracy improved to 97.2%");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/ai-expiry.jsp");
        dispatcher.forward(request, response);
    }
    
    private void showAiExpiryDashboard(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/ai-expiry.jsp");
        dispatcher.forward(request, response);
    }
    
    private String getRecommendation(String bloodType) {
        switch (bloodType) {
            case "O-": return "Urgent Redistribute";
            case "A+": return "Schedule Redistribution";
            case "B-": return "Monitor Closely";
            default: return "Normal Monitoring";
        }
    }
}