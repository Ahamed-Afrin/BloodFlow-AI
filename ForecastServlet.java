package net.blood.jsp.jdbc.servlet;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/forecast")
public class ForecastServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        // Check if action is null and set a default action
        if (action == null) {
            action = "viewForecast"; // Set a default action
        }

        switch (action) {
            case "viewForecast":
                viewForecast(request, response);
                break;
            // Add other cases as needed
            default:
                viewForecast(request, response);
                break;
        }
    }

    private void viewForecast(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Logic to retrieve and display forecast data
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/forecast.jsp");
        dispatcher.forward(request, response);
    }
}
