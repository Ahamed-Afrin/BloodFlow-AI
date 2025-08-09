package net.blood.jsp.jdbc.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import net.blood.jsp.jdbc.dao.NgoRequestDao;
import net.blood.jsp.jdbc.model.NgoRequest;

@WebServlet("/alerts")
public class AlertServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private NgoRequestDao requestDao;

    public void init() {
        requestDao = new NgoRequestDao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        // Check if action is null and set a default action
        if (action == null) {
            action = "all"; // Default action to show all alerts
        }

        try {
            switch (action) {
                case "urgent":
                    showUrgentAlerts(request, response);
                    break;
                case "lowStock":
                    showLowStockAlerts(request, response);
                    break;
                case "all":
                default:
                    showAllAlerts(request, response);
                    break;
            }
        } catch (SQLException ex) {
            // Log the exception (consider using a logging framework)
            throw new ServletException("Database error: " + ex.getMessage(), ex);
        }
    }

    private void showAllAlerts(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        List<NgoRequest> allRequests = requestDao.selectAllRequests();
        request.setAttribute("alerts", allRequests);
        request.setAttribute("alertType", "All Requests");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/alert.jsp");
        dispatcher.forward(request, response);
    }

    private void showUrgentAlerts(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        List<NgoRequest> allRequests = requestDao.selectAllRequests();
        List<NgoRequest> urgentRequests = new ArrayList<>();

        // Filter urgent requests
        for (NgoRequest req : allRequests) {
            if (req.getUrgencyLevel().equals("HIGH")) {
                urgentRequests.add(req);
            }
        }

        request.setAttribute("alerts", urgentRequests);
        request.setAttribute("alertType", "Urgent Requests");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/alert.jsp");
        dispatcher.forward(request, response);
    }

    private void showLowStockAlerts(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        // This would typically check blood stock levels
        // For demo purposes, showing all requests
        List<NgoRequest> allRequests = requestDao.selectAllRequests();
        request.setAttribute("alerts", allRequests);
        request.setAttribute("alertType", "Low Stock Alerts");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/alert.jsp");
        dispatcher.forward(request, response);
    }
}
