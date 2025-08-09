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

@WebServlet("/bloodstock")
public class BloodStockServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        
        switch (action) {
            case "update":
                updateStock(request, response);
                break;
            case "add":
                addStock(request, response);
                break;
            case "remove":
                removeStock(request, response);
                break;
            default:
                viewStock(request, response);
                break;
        }
    }
    
    private void viewStock(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Generate sample blood stock data
        List<Map<String, Object>> bloodStock = new ArrayList<>();
        String[] bloodTypes = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        
        for (String bloodType : bloodTypes) {
            Map<String, Object> stock = new HashMap<>();
            stock.put("bloodType", bloodType);
            stock.put("quantity", (int)(Math.random() * 100) + 10);
            stock.put("expiryDate", "2024-12-31");
            stock.put("status", (int)(Math.random() * 100) > 20 ? "Available" : "Low Stock");
            bloodStock.add(stock);
        }
        
        request.setAttribute("bloodStock", bloodStock);
        RequestDispatcher dispatcher = request.getRequestDispatcher("blood-stock.jsp");
        dispatcher.forward(request, response);
    }
    
    private void updateStock(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Implementation for updating stock
        String bloodType = request.getParameter("bloodType");
        // Update logic would go here
        request.setAttribute("message", "Stock updated for " + bloodType);
        viewStock(request, response);
    }
    
    private void addStock(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Implementation for adding stock
        viewStock(request, response);
    }
    
    private void removeStock(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Implementation for removing stock
        viewStock(request, response);
    }
}