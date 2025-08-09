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

@WebServlet("/predictiveAnalyticsServlet")
public class PredictiveAnalyticsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        String period = request.getParameter("period");
        String bloodType = request.getParameter("bloodType");
        String region = request.getParameter("region");
        String model = request.getParameter("model");
        
        switch (action != null ? action : "demandForecast") {
            case "demandForecast":
                generateDemandForecast(request, response, period, bloodType, region, model);
                break;
            case "seasonalAnalysis":
                performSeasonalAnalysis(request, response, period);
                break;
            case "eventImpact":
                analyzeEventImpact(request, response, period, region);
                break;
            case "supplyPlanning":
                generateSupplyPlanning(request, response, period, region);
                break;
            case "riskAssessment":
                performRiskAssessment(request, response, region);
                break;
            default:
                showAnalyticsDashboard(request, response);
                break;
        }
    }
    
    private void generateDemandForecast(HttpServletRequest request, HttpServletResponse response,
                                      String period, String bloodType, String region, String model)
            throws ServletException, IOException {
        List<Map<String, Object>> demandForecast = new ArrayList<>();
        
        String[] bloodTypes = {"O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+"};
        for (String type : bloodTypes) {
            if (bloodType == null || bloodType.isEmpty() || bloodType.equals(type)) {
                Map<String, Object> forecast = new HashMap<>();
                forecast.put("bloodType", type);
                forecast.put("currentDemand", 1200 + (int)(Math.random() * 400));
                forecast.put("predictedDemand", 1300 + (int)(Math.random() * 500));
                forecast.put("trend", Math.random() > 0.5 ? "increasing" : "stable");
                forecast.put("confidence", 85 + (Math.random() * 15));
                forecast.put("riskLevel", getRiskLevel(type));
                demandForecast.add(forecast);
            }
        }
        
        // Regional demand data
        List<Map<String, Object>> regionalDemand = new ArrayList<>();
        String[] regions = {"North India", "South India", "West India", "East India"};
        for (String reg : regions) {
            if (region == null || region.isEmpty() || region.toLowerCase().contains(reg.toLowerCase().substring(0, 4))) {
                Map<String, Object> regData = new HashMap<>();
                regData.put("region", reg);
                regData.put("currentDemand", 900 + (int)(Math.random() * 600));
                regData.put("predictedDemand", 1000 + (int)(Math.random() * 700));
                regData.put("change", (int)(Math.random() * 40) - 10);
                regData.put("riskLevel", Math.random() > 0.7 ? "High" : (Math.random() > 0.4 ? "Medium" : "Low"));
                regionalDemand.add(regData);
            }
        }
        
        // Key insights
        List<Map<String, Object>> insights = new ArrayList<>();
        Map<String, Object> insight1 = new HashMap<>();
        insight1.put("type", "high_demand");
        insight1.put("title", "High Demand Alert");
        insight1.put("message", "O- blood demand expected to increase by 35% next week");
        insight1.put("confidence", 89.2);
        insight1.put("reason", "Festival season");
        insights.add(insight1);
        
        Map<String, Object> insight2 = new HashMap<>();
        insight2.put("type", "surplus");
        insight2.put("title", "Supply Surplus");
        insight2.put("message", "AB+ blood likely to have 20% surplus in next 15 days");
        insight2.put("confidence", 76.8);
        insight2.put("reason", "Opportunity for redistribution");
        insights.add(insight2);
        
        request.setAttribute("demandForecast", demandForecast);
        request.setAttribute("regionalDemand", regionalDemand);
        request.setAttribute("insights", insights);
        request.setAttribute("forecastPeriod", period != null ? period : "30");
        request.setAttribute("modelType", model != null ? model : "ml");
        request.setAttribute("message", "Demand forecast generated using " + 
                           (model != null ? model : "Machine Learning") + " model for " + 
                           (period != null ? period : "30") + " days" +
                           (bloodType != null ? " (Blood Type: " + bloodType + ")" : "") +
                           (region != null ? " (Region: " + region + ")" : ""));
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("predictive-analytics.jsp");
        dispatcher.forward(request, response);
    }
    
    private void performSeasonalAnalysis(HttpServletRequest request, HttpServletResponse response, String period)
            throws ServletException, IOException {
        List<Map<String, Object>> seasonalPatterns = new ArrayList<>();
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        
        for (String month : months) {
            Map<String, Object> pattern = new HashMap<>();
            pattern.put("month", month);
            pattern.put("demandIndex", 80 + (int)(Math.random() * 50));
            pattern.put("trend", Math.random() > 0.5 ? "high" : "normal");
            seasonalPatterns.add(pattern);
        }
        
        request.setAttribute("seasonalPatterns", seasonalPatterns);
        request.setAttribute("message", "Seasonal analysis completed. Identified peak demand periods and seasonal trends.");
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("predictive-analytics.jsp");
        dispatcher.forward(request, response);
    }
    
    private void analyzeEventImpact(HttpServletRequest request, HttpServletResponse response, String period, String region)
            throws ServletException, IOException {
        List<Map<String, Object>> eventImpacts = new ArrayList<>();
        
        Map<String, Object> event1 = new HashMap<>();
        event1.put("event", "Festival Season");
        event1.put("impact", "High");
        event1.put("demandIncrease", 35);
        event1.put("duration", "7 days");
        event1.put("recommendation", "Increase collection drives");
        eventImpacts.add(event1);
        
        Map<String, Object> event2 = new HashMap<>();
        event2.put("event", "Holiday Travel");
        event2.put("impact", "Medium");
        event2.put("demandIncrease", 20);
        event2.put("duration", "10 days");
        event2.put("recommendation", "Prepare emergency reserves");
        eventImpacts.add(event2);
        
        request.setAttribute("eventImpacts", eventImpacts);
        request.setAttribute("message", "Event impact analysis completed. Found " + eventImpacts.size() + 
                           " significant events affecting blood demand" + 
                           (region != null ? " in " + region : ""));
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("predictive-analytics.jsp");
        dispatcher.forward(request, response);
    }
    
    private void generateSupplyPlanning(HttpServletRequest request, HttpServletResponse response, String period, String region)
            throws ServletException, IOException {
        Map<String, Object> supplyPlan = new HashMap<>();
        supplyPlan.put("immediateActions", new String[]{
            "Increase O- collection by 40%",
            "Deploy mobile units to colleges",
            "Alert partner hospitals",
            "Prepare emergency protocols"
        });
        
        Map<String, Object> inventoryPlan = new HashMap<>();
        inventoryPlan.put("optimalLevels", new HashMap<String, Integer>() {
			
			private static final long serialVersionUID = 1L;

		{
            put("O-", 1500);
            put("O+", 2400);
            put("A-", 1800);
            put("A+", 2200);
            put("B-", 1200);
            put("B+", 1600);
            put("AB-", 800);
            put("AB+", 1000);
        }});
        inventoryPlan.put("currentGap", calculateCurrentInventoryGap());
        supplyPlan.put("inventoryPlan", inventoryPlan);
        
        request.setAttribute("supplyPlan", supplyPlan);
        request.setAttribute("message", "Supply planning completed for " + (region != null ? region : "all regions") + 
                           " for the period of " + (period != null ? period : "30 days") + ".");
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("predictive-analytics.jsp");
        dispatcher.forward(request, response);
    }
    
    private void performRiskAssessment(HttpServletRequest request, HttpServletResponse response, String region)
            throws ServletException, IOException {
        Map<String, Object> riskAssessment = new HashMap<>();
        riskAssessment.put("highestRiskTypes", new String[]{"O-", "B-"});
        riskAssessment.put("criticalRegions", new String[]{"North India", "West India"});
        riskAssessment.put("mitigationStrategies", new String[]{
            "Prioritize mobile blood drives in high-risk areas",
            "Increase donor retention programs",
            "Implement contingency agreements with neighboring regions"
        });
        
        request.setAttribute("riskAssessment", riskAssessment);
        request.setAttribute("message", "Risk assessment completed" + 
                           (region != null ? " for " + region : " for all regions") + 
                           ". Identified critical risk factors and mitigation strategies.");
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("predictive-analytics.jsp");
        dispatcher.forward(request, response);
    }
    
    private void showAnalyticsDashboard(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("message", "Blood Bank Analytics Dashboard - Select an analysis option");
        RequestDispatcher dispatcher = request.getRequestDispatcher("predictive-analytics.jsp");
        dispatcher.forward(request, response);
    }
    
    private String getRiskLevel(String bloodType) {
        if (bloodType.equals("O-") || bloodType.equals("B-")) {
            return "High";
        } else if (bloodType.equals("AB-") || bloodType.equals("A-")) {
            return "Medium";
        }
        return "Low";
    }
    
    private Map<String, Integer> calculateCurrentInventoryGap() {
        Map<String, Integer> gap = new HashMap<>();
        String[] bloodTypes = {"O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+"};
        for (String type : bloodTypes) {
            gap.put(type, (int)(Math.random() * 500) - 200);
        }
        return gap;
    }
}
