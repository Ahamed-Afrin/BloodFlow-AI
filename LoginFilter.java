package net.blood.jsp.jdbc.filter;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class LoginFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization code if needed
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Get the session
        HttpSession session = httpRequest.getSession(false);
        
        // Check if user is logged in
        boolean isLoggedIn = (session != null && session.getAttribute("hospital") != null);
        
        // Get the requested URI
        String requestURI = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();
        
        // Check if this is an AJAX request
        boolean isAjaxRequest = "XMLHttpRequest".equals(httpRequest.getHeader("X-Requested-With"));
        
        if (isLoggedIn) {
            // User is logged in, continue with the request
            chain.doFilter(request, response);
        } else {
            // User is not logged in
            if (isAjaxRequest) {
                // For AJAX requests, return 401 Unauthorized
                httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                httpResponse.setContentType("application/json");
                httpResponse.getWriter().write("{\"error\":\"Authentication required\",\"redirect\":\"/login\"}");
            } else {
                // For regular requests, redirect to login page
                String loginURL = contextPath + "/login";
                
                // Store the original requested URL in session for redirect after login
                HttpSession newSession = httpRequest.getSession(true);
                newSession.setAttribute("redirectAfterLogin", requestURI);
                
                httpResponse.sendRedirect(loginURL);
            }
        }
    }
    
    @Override
    public void destroy() {
        // Cleanup code if needed
    }
}