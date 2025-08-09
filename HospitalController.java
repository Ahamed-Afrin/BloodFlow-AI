package net.blood.jsp.jdbc.servlet;


import net.blood.jsp.jdbc.dao.HospitalDao;
import net.blood.jsp.jdbc.model.Hospital;
import net.blood.jsp.jdbc.service.NotificationService;
import net.blood.jsp.jdbc.util.PasswordUtil;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.regex.Pattern;

@WebServlet("/hospitalController")
public class HospitalController extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private HospitalDao hospitalDao;
    private NotificationService notificationService;
    
    // Email validation pattern
    private static final String EMAIL_PATTERN = 
        "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    
    private static final Pattern pattern = Pattern.compile(EMAIL_PATTERN);
    
    @Override
    public void init() throws ServletException {
        hospitalDao = new HospitalDao();
        notificationService = new NotificationService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "showRegister";
        }
        
        switch (action) {
            case "showRegister":
                showRegisterForm(request, response);
                break;
            case "showLogin":
                showLoginForm(request, response);
                break;
            case "logout":
                logout(request, response);
                break;
            case "dashboard":
                showDashboard(request, response);
                break;
            default:
                showRegisterForm(request, response);
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if (action == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action parameter is missing");
            return;
        }
        
        switch (action) {
            case "register":
                registerHospital(request, response);
                break;
            case "login":
                loginHospital(request, response);
                break;
            case "checkEmail":
                checkEmailAvailability(request, response);
                break;
            case "checkLicense":
                checkLicenseAvailability(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action");
                break;
        }
    }
    
    private void showRegisterForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/hospitalregister.jsp");
        dispatcher.forward(request, response);
    }
    
    private void showLoginForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/hospitallogin.jsp");
        dispatcher.forward(request, response);
    }
    
    private void registerHospital(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Get form parameters
            String name = request.getParameter("name");
            String location = request.getParameter("location");
            String district = request.getParameter("district");
            String state = request.getParameter("state");
            String contactNumber = request.getParameter("contactNumber");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String confirmPassword = request.getParameter("confirmPassword");
            String licenseNumber = request.getParameter("licenseNumber");
            String capacityStr = request.getParameter("capacity");
            String hospitalType = request.getParameter("hospitalType");
            String bloodBankStr = request.getParameter("bloodBankAvailable");
            String latitudeStr = request.getParameter("latitude");
            String longitudeStr = request.getParameter("longitude");
            
            // Validation
            if (!validateRegistrationInput(name, location, district, state, contactNumber, 
                                         email, password, confirmPassword, licenseNumber, 
                                         capacityStr, hospitalType, request, response)) {
                return;
            }
            
            // Check if email already exists
            if (hospitalDao.emailExists(email)) {
                request.setAttribute("errorMessage", "Email already registered. Please use a different email.");
                showRegisterForm(request, response);
                return;
            }
            
            // Check if license number already exists
            if (HospitalDao.licenseExists(licenseNumber)) {
                request.setAttribute("errorMessage", "License number already registered. Please check your license number.");
                showRegisterForm(request, response);
                return;
            }
            
            // Parse numeric values
            int capacity = Integer.parseInt(capacityStr);
            boolean bloodBankAvailable = "on".equals(bloodBankStr) || "true".equals(bloodBankStr);
            double latitude = latitudeStr != null && !latitudeStr.isEmpty() ? Double.parseDouble(latitudeStr) : 0.0;
            double longitude = longitudeStr != null && !longitudeStr.isEmpty() ? Double.parseDouble(longitudeStr) : 0.0;
            
            // Hash password
            String hashedPassword = PasswordUtil.hashPassword(password);
            
            // Create Hospital object
            Hospital hospital = new Hospital(name, location, district, state, 
                                           contactNumber, email, hashedPassword, 
                                           licenseNumber, capacity, hospitalType);
            hospital.setBloodBankAvailable(bloodBankAvailable);
            hospital.setLatitude(latitude);
            hospital.setLongitude(longitude);
            
            // Save to database
            boolean isRegistered = hospitalDao.registerHospital(hospital);
            
            if (isRegistered) {
                // Send registration confirmation email
                notificationService.sendRegistrationConfirmation(email, name);
                
                request.setAttribute("successMessage", 
                    "Registration successful! Your application is pending admin approval. " +
                    "You will receive an email confirmation once approved.");
                showLoginForm(request, response);
            } else {
                request.setAttribute("errorMessage", "Registration failed. Please try again.");
                showRegisterForm(request, response);
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid numeric values provided.");
            showRegisterForm(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "An error occurred during registration. Please try again.");
            showRegisterForm(request, response);
        }
    }
    
    private void loginHospital(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // Basic validation
        if (email == null || email.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Email and password are required.");
            showLoginForm(request, response);
            return;
        }
        
        // Hash the input password
        String hashedPassword = PasswordUtil.hashPassword(password);
        
        // Validate login
        Hospital hospital = hospitalDao.validateLogin(email, hashedPassword);
        
        if (hospital != null) {
            // Check if hospital is approved
            if (!"APPROVED".equals(hospital.getStatus())) {
                String statusMessage;
                switch (hospital.getStatus()) {
                    case "PENDING":
                        statusMessage = "Your account is pending admin approval.";
                        break;
                    case "REJECTED":
                        statusMessage = "Your account has been rejected. Please contact admin.";
                        break;
                    case "SUSPENDED":
                        statusMessage = "Your account has been suspended. Please contact admin.";
                        break;
                    default:
                        statusMessage = "Your account is not active.";
                }
                request.setAttribute("errorMessage", statusMessage);
                showLoginForm(request, response);
                return;
            }
            
            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("hospital", hospital);
            session.setAttribute("hospitalId", hospital.getHospitalId());
            session.setAttribute("hospitalName", hospital.getName());
            session.setAttribute("userType", "HOSPITAL");
            
            // Redirect to dashboard
            response.sendRedirect(request.getContextPath() + "/HospitalController?action=dashboard");
        } else {
            request.setAttribute("errorMessage", "Invalid email or password.");
            showLoginForm(request, response);
        }
    }
    
    private void showDashboard(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("hospital") == null) {
            response.sendRedirect(request.getContextPath() + "/HospitalController?action=showLogin");
            return;
        }
        
        Hospital hospital = (Hospital) session.getAttribute("hospital");
        request.setAttribute("hospital", hospital);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/hospitaldashboard.jsp");
        dispatcher.forward(request, response);
    }
    
    private void logout(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect(request.getContextPath() + "/");
    }
    
    // AJAX endpoint to check email availability
    private void checkEmailAvailability(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        String email = request.getParameter("email");
        if (email == null || email.trim().isEmpty()) {
            out.print("{\"available\": false, \"message\": \"Email is required\"}");
            return;
        }
        
        boolean exists = hospitalDao.emailExists(email);
        if (exists) {
            out.print("{\"available\": false, \"message\": \"Email already registered\"}");
        } else {
            out.print("{\"available\": true, \"message\": \"Email is available\"}");
        }
        out.flush();
    }
    
    // AJAX endpoint to check license availability
    private void checkLicenseAvailability(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        String licenseNumber = request.getParameter("licenseNumber");
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            out.print("{\"available\": false, \"message\": \"License number is required\"}");
            return;
        }
        
        boolean exists = HospitalDao.licenseExists(licenseNumber);
        if (exists) {
            out.print("{\"available\": false, \"message\": \"License number already registered\"}");
        } else {
            out.print("{\"available\": true, \"message\": \"License number is available\"}");
        }
        out.flush();
    }
    
    // Validation helper method
    private boolean validateRegistrationInput(String name, String location, String district, 
                                            String state, String contactNumber, String email, 
                                            String password, String confirmPassword, 
                                            String licenseNumber, String capacityStr, 
                                            String hospitalType, HttpServletRequest request, 
                                            HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check for empty fields
        if (name == null || name.trim().isEmpty() ||
            location == null || location.trim().isEmpty() ||
            district == null || district.trim().isEmpty() ||
            state == null || state.trim().isEmpty() ||
            contactNumber == null || contactNumber.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            password == null || password.trim().isEmpty() ||
            confirmPassword == null || confirmPassword.trim().isEmpty() ||
            licenseNumber == null || licenseNumber.trim().isEmpty() ||
            capacityStr == null || capacityStr.trim().isEmpty() ||
            hospitalType == null || hospitalType.trim().isEmpty()) {
            
            request.setAttribute("errorMessage", "All fields are required.");
            showRegisterForm(request, response);
            return false;
        }
        
        // Validate email format
        if (!pattern.matcher(email).matches()) {
            request.setAttribute("errorMessage", "Invalid email format.");
            showRegisterForm(request, response);
            return false;
        }
        
        // Validate password strength
        if (password.length() < 8) {
            request.setAttribute("errorMessage", "Password must be at least 8 characters long.");
            showRegisterForm(request, response);
            return false;
        }
        
        // Check password confirmation
        if (!password.equals(confirmPassword)) {
            request.setAttribute("errorMessage", "Passwords do not match.");
            showRegisterForm(request, response);
            return false;
        }
        
        // Validate contact number
        if (!contactNumber.matches("\\d{10}")) {
            request.setAttribute("errorMessage", "Contact number must be 10 digits.");
            showRegisterForm(request, response);
            return false;
        }
        
        // Validate capacity
        try {
            int capacity = Integer.parseInt(capacityStr);
            if (capacity <= 0) {
                request.setAttribute("errorMessage", "Capacity must be a positive number.");
                showRegisterForm(request, response);
                return false;
            }
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid capacity value.");
            showRegisterForm(request, response);
            return false;
        }
        
        return true;
    }
}
