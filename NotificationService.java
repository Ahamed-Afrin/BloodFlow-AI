package net.blood.jsp.jdbc.service;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NotificationService {
    
 
    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final String SMTP_PORT = "587";
    private static final String SMTP_USERNAME = "your-email@gmail.com"; // Replace with your email
    private static final String SMTP_PASSWORD = "your-app-password";    // Replace with your app password
    private static final String FROM_EMAIL = "noreply@bloodflowai.com";
    private static final String FROM_NAME = "BloodFlowAI System";
    
    private final ExecutorService emailExecutor;
    private final Session mailSession;
    
    public NotificationService() {
        // Create thread pool for async email sending
        this.emailExecutor = Executors.newFixedThreadPool(5);
        
        // Configure email session
        Properties props = new Properties();
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.ssl.trust", SMTP_HOST);
        
        this.mailSession = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SMTP_USERNAME, SMTP_PASSWORD);
            }
        });
    }
    
    /**
     * Send registration confirmation email
     */
    public void sendRegistrationConfirmation(String toEmail, String hospitalName) {
        emailExecutor.submit(() -> {
            try {
                String subject = "Welcome to BloodFlowAI - Registration Successful";
                String htmlContent = buildRegistrationEmailHtml(hospitalName);
                
                sendEmail(toEmail, subject, htmlContent, true);
                System.out.println("Registration confirmation sent to: " + toEmail);
                
            } catch (Exception e) {
                System.err.println("Failed to send registration confirmation: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
    
    /**
     * Send hospital approval notification
     */
    public void sendApprovalNotification(String toEmail, String hospitalName, boolean approved) {
        emailExecutor.submit(() -> {
            try {
                String subject = approved ? 
                    "BloodFlowAI Account Approved - Welcome!" : 
                    "BloodFlowAI Account Application Update";
                    
                String htmlContent = approved ? 
                    buildApprovalEmailHtml(hospitalName) : 
                    buildRejectionEmailHtml(hospitalName);
                
                sendEmail(toEmail, subject, htmlContent, true);
                System.out.println("Approval notification sent to: " + toEmail);
                
            } catch (Exception e) {
                System.err.println("Failed to send approval notification: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
    
    /**
     * Send blood expiry alert email
     */
    public void sendExpiryAlert(String toEmail, String hospitalName, String bloodType, int units, int daysToExpiry) {
        emailExecutor.submit(() -> {
            try {
                String subject = "URGENT: Blood Stock Expiry Alert - " + bloodType;
                String htmlContent = buildExpiryAlertHtml(hospitalName, bloodType, units, daysToExpiry);
                
                sendEmail(toEmail, subject, htmlContent, true);
                System.out.println("Expiry alert sent to: " + toEmail);
                
            } catch (Exception e) {
                System.err.println("Failed to send expiry alert: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
    
    /**
     * Send blood shortage alert
     */
    public void sendShortageAlert(String toEmail, String hospitalName, String bloodType, String urgencyLevel) {
        emailExecutor.submit(() -> {
            try {
                String subject = "SHORTAGE ALERT: " + bloodType + " Blood - " + urgencyLevel + " Priority";
                String htmlContent = buildShortageAlertHtml(hospitalName, bloodType, urgencyLevel);
                
                sendEmail(toEmail, subject, htmlContent, true);
                System.out.println("Shortage alert sent to: " + toEmail);
                
            } catch (Exception e) {
                System.err.println("Failed to send shortage alert: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
    
    /**
     * Send redistribution request notification
     */
    public void sendRedistributionRequest(String toEmail, String hospitalName, String fromHospital, 
                                        String bloodType, int units, String urgency) {
        emailExecutor.submit(() -> {
            try {
                String subject = "Blood Redistribution Request - " + bloodType + " (" + urgency + ")";
                String htmlContent = buildRedistributionRequestHtml(hospitalName, fromHospital, bloodType, units, urgency);
                
                sendEmail(toEmail, subject, htmlContent, true);
                System.out.println("Redistribution request sent to: " + toEmail);
                
            } catch (Exception e) {
                System.err.println("Failed to send redistribution request: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
    
    /**
     * Send password reset email
     */
    public void sendPasswordReset(String toEmail, String hospitalName, String resetToken) {
        emailExecutor.submit(() -> {
            try {
                String subject = "BloodFlowAI - Password Reset Request";
                String htmlContent = buildPasswordResetHtml(hospitalName, resetToken);
                
                sendEmail(toEmail, subject, htmlContent, true);
                System.out.println("Password reset email sent to: " + toEmail);
                
            } catch (Exception e) {
                System.err.println("Failed to send password reset email: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
    
    /**
     * Core email sending method
     */
    private void sendEmail(String toEmail, String subject, String content, boolean isHtml) throws MessagingException {
        Message message = new MimeMessage(mailSession);
        
        // Set sender
        try {
			message.setFrom(new InternetAddress(FROM_EMAIL, FROM_NAME));
		} catch (UnsupportedEncodingException | MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        // Set recipient
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
        
        // Set subject
        message.setSubject(subject);
        
        // Set content
        if (isHtml) {
            message.setContent(content, "text/html; charset=utf-8");
        } else {
            message.setText(content);
        }
        
        // Set sent date
        message.setSentDate(new Date());
        
        // Send email
        Transport.send(message);
    }
    
    /**
     * Build registration confirmation email HTML
     */
    private String buildRegistrationEmailHtml(String hospitalName) {
        return "<!DOCTYPE html>" +
                "<html><head><meta charset='UTF-8'><title>Welcome to BloodFlowAI</title></head>" +
                "<body style='font-family: Arial, sans-serif; line-height: 1.6; color: #333;'>" +
                "<div style='max-width: 600px; margin: 0 auto; padding: 20px;'>" +
                "<div style='background: linear-gradient(135deg, #e74c3c, #c0392b); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0;'>" +
                "<h1 style='margin: 0; font-size: 28px;'>🩸 Welcome to BloodFlowAI</h1>" +
                "<p style='margin: 10px 0 0 0; font-size: 16px;'>AI-Powered Blood Management System</p>" +
                "</div>" +
                "<div style='background: #f8f9fa; padding: 30px; border-radius: 0 0 10px 10px;'>" +
                "<h2 style='color: #2c3e50; margin-top: 0;'>Registration Successful!</h2>" +
                "<p>Dear <strong>" + hospitalName + "</strong>,</p>" +
                "<p>Thank you for registering with BloodFlowAI! Your hospital registration has been received and is currently under review by our admin team.</p>" +
                "<div style='background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #3498db;'>" +
                "<h3 style='margin-top: 0; color: #2c3e50;'>Next Steps:</h3>" +
                "<ol>" +
                "<li>Our team will verify your hospital credentials</li>" +
                "<li>You'll receive an approval email within 2-3 business days</li>" +
                "<li>Once approved, you can access the full BloodFlowAI dashboard</li>" +
                "</ol>" +
                "</div>" +
                "<div style='background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #27ae60;'>" +
                "<h3 style='margin-top: 0; color: #2c3e50;'>What You'll Get:</h3>" +
                "<ul>" +
                "<li>🧠 AI-powered blood expiry prediction</li>" +
                "<li>🏥 Inter-hospital blood sharing network</li>" +
                "<li>📱 Real-time alerts and notifications</li>" +
                "<li>📊 Advanced analytics and reporting</li>" +
                "<li>🤝 Trust-based collaboration system</li>" +
                "</ul>" +
                "</div>" +
                "<p>If you have any questions, please contact our support team at <a href='mailto:support@bloodflowai.com'>support@bloodflowai.com</a></p>" +
                "<p>Best regards,<br><strong>The BloodFlowAI Team</strong></p>" +
                "</div>" +
                "<div style='text-align: center; padding: 20px; color: #7f8c8d; font-size: 12px;'>" +
                "<p>© 2024 BloodFlowAI. All rights reserved.</p>" +
                "</div>" +
                "</div></body></html>";
    }
    
    /**
     * Build approval email HTML
     */
    private String buildApprovalEmailHtml(String hospitalName) {
        return "<!DOCTYPE html>" +
                "<html><head><meta charset='UTF-8'><title>Account Approved - BloodFlowAI</title></head>" +
                "<body style='font-family: Arial, sans-serif; line-height: 1.6; color: #333;'>" +
                "<div style='max-width: 600px; margin: 0 auto; padding: 20px;'>" +
                "<div style='background: linear-gradient(135deg, #27ae60, #219a52); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0;'>" +
                "<h1 style='margin: 0; font-size: 28px;'>🎉 Account Approved!</h1>" +
                "<p style='margin: 10px 0 0 0; font-size: 16px;'>Welcome to the BloodFlowAI Network</p>" +
                "</div>" +
                "<div style='background: #f8f9fa; padding: 30px; border-radius: 0 0 10px 10px;'>" +
                "<h2 style='color: #2c3e50; margin-top: 0;'>Congratulations " + hospitalName + "!</h2>" +
                "<p>Your hospital has been successfully verified and approved for the BloodFlowAI network.</p>" +
                "<div style='background: white; padding: 20px; border-radius: 8px; margin: 20px 0; text-align: center;'>" +
                "<a href='#' style='background: linear-gradient(135deg, #e74c3c, #c0392b); color: white; padding: 15px 30px; text-decoration: none; border-radius: 8px; font-weight: bold; display: inline-block;'>Access Your Dashboard</a>" +
                "</div>" +
                "<p>You can now:</p>" +
                "<ul>" +
                "<li>✅ Manage your blood inventory</li>" +
                "<li>✅ Receive AI-powered expiry alerts</li>" +
                "<li>✅ Participate in blood redistribution</li>" +
                "<li>✅ Connect with other hospitals</li>" +
                "<li>✅ Access advanced analytics</li>" +
                "</ul>" +
                "<p>Thank you for joining our mission to save lives through better blood management.</p>" +
                "<p>Best regards,<br><strong>The BloodFlowAI Team</strong></p>" +
                "</div>" +
                "</div></body></html>";
    }
    
    /**
     * Build rejection email HTML
     */
    private String buildRejectionEmailHtml(String hospitalName) {
        return "<!DOCTYPE html>" +
                "<html><head><meta charset='UTF-8'><title>Application Update - BloodFlowAI</title></head>" +
                "<body style='font-family: Arial, sans-serif; line-height: 1.6; color: #333;'>" +
                "<div style='max-width: 600px; margin: 0 auto; padding: 20px;'>" +
                "<div style='background: linear-gradient(135deg, #f39c12, #e67e22); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0;'>" +
                "<h1 style='margin: 0; font-size: 28px;'>Application Update</h1>" +
                "</div>" +
                "<div style='background: #f8f9fa; padding: 30px; border-radius: 0 0 10px 10px;'>" +
                "<h2 style='color: #2c3e50; margin-top: 0;'>Dear " + hospitalName + ",</h2>" +
                "<p>We have reviewed your BloodFlowAI registration application. Unfortunately, we cannot approve your account at this time.</p>" +
                "<p>This may be due to:</p>" +
                "<ul>" +
                "<li>Incomplete documentation</li>" +
                "<li>Verification issues with provided credentials</li>" +
                "<li>Missing required licenses or certifications</li>" +
                "</ul>" +
                "<p>Please contact our support team at <a href='mailto:support@bloodflowai.com'>support@bloodflowai.com</a> for more information and to resubmit your application.</p>" +
                "<p>Best regards,<br><strong>The BloodFlowAI Team</strong></p>" +
                "</div>" +
                "</div></body></html>";
    }
    
    /**
     * Build expiry alert email HTML
     */
    private String buildExpiryAlertHtml(String hospitalName, String bloodType, int units, int daysToExpiry) {
        String urgencyColor = daysToExpiry <= 1 ? "#e74c3c" : daysToExpiry <= 2 ? "#f39c12" : "#f1c40f";
        String urgencyText = daysToExpiry <= 1 ? "CRITICAL" : daysToExpiry <= 2 ? "HIGH" : "MEDIUM";
        
        return "<!DOCTYPE html>" +
                "<html><head><meta charset='UTF-8'><title>Blood Expiry Alert</title></head>" +
                "<body style='font-family: Arial, sans-serif; line-height: 1.6; color: #333;'>" +
                "<div style='max-width: 600px; margin: 0 auto; padding: 20px;'>" +
                "<div style='background: " + urgencyColor + "; color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0;'>" +
                "<h1 style='margin: 0; font-size: 28px;'>⚠️ BLOOD EXPIRY ALERT</h1>" +
                "<p style='margin: 10px 0 0 0; font-size: 16px;'>Priority: " + urgencyText + "</p>" +
                "</div>" +
                "<div style='background: #f8f9fa; padding: 30px; border-radius: 0 0 10px 10px;'>" +
                "<h2 style='color: #2c3e50; margin-top: 0;'>Dear " + hospitalName + ",</h2>" +
                "<div style='background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid " + urgencyColor + ";'>" +
                "<h3 style='margin-top: 0; color: #2c3e50;'>Alert Details:</h3>" +
                "<p><strong>Blood Type:</strong> " + bloodType + "</p>" +
                "<p><strong>Units Expiring:</strong> " + units + " unit(s)</p>" +
                "<p><strong>Days to Expiry:</strong> " + daysToExpiry + " day(s)</p>" +
                "</div>" +
                "<div style='background: white; padding: 20px; border-radius: 8px; margin: 20px 0;'>" +
                "<h3 style='margin-top: 0; color: #2c3e50;'>Recommended Actions:</h3>" +
                "<ol>" +
                "<li>Check for immediate patient needs in your hospital</li>" +
                "<li>Consider redistributing to nearby hospitals</li>" +
                "<li>Contact regional blood banks for emergency usage</li>" +
                "<li>Update your inventory management system</li>" +
                "</ol>" +
                "</div>" +
                "<p>This alert was generated by BloodFlowAI's predictive system to help minimize blood wastage.</p>" +
                "<p>Best regards,<br><strong>BloodFlowAI Alert System</strong></p>" +
                "</div>" +
                "</div></body></html>";
    }
    
    /**
     * Build shortage alert email HTML
     */
    private String buildShortageAlertHtml(String hospitalName, String bloodType, String urgencyLevel) {
        return "<!DOCTYPE html>" +
                "<html><head><meta charset='UTF-8'><title>Blood Shortage Alert</title></head>" +
                "<body style='font-family: Arial, sans-serif; line-height: 1.6; color: #333;'>" +
                "<div style='max-width: 600px; margin: 0 auto; padding: 20px;'>" +
                "<div style='background: linear-gradient(135deg, #e74c3c, #c0392b); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0;'>" +
                "<h1 style='margin: 0; font-size: 28px;'>🚨 SHORTAGE ALERT</h1>" +
                "<p style='margin: 10px 0 0 0; font-size: 16px;'>Urgent: " + bloodType + " Blood</p>" +
                "</div>" +
                "<div style='background: #f8f9fa; padding: 30px; border-radius: 0 0 10px 10px;'>" +
                "<h2 style='color: #2c3e50; margin-top: 0;'>Dear " + hospitalName + ",</h2>" +
                "<p>Our AI system has detected a potential shortage of <strong>" + bloodType + "</strong> blood in your region.</p>" +
                "<div style='background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #e74c3c;'>" +
                "<p><strong>Priority Level:</strong> " + urgencyLevel + "</p>" +
                "<p><strong>Blood Type:</strong> " + bloodType + "</p>" +
                "<p><strong>Predicted Impact:</strong> Regional shortage expected within 72 hours</p>" +
                "</div>" +
                "<p>Please consider organizing blood donation drives or coordinating with nearby hospitals to meet the anticipated demand.</p>" +
                "<p>Best regards,<br><strong>BloodFlowAI Prediction System</strong></p>" +
                "</div>" +
                "</div></body></html>";
    }
    
    /**
     * Build redistribution request email HTML
     */
    private String buildRedistributionRequestHtml(String hospitalName, String fromHospital, 
                                                  String bloodType, int units, String urgency) {
        return "<!DOCTYPE html>" +
                "<html><head><meta charset='UTF-8'><title>Blood Redistribution Request</title></head>" +
                "<body style='font-family: Arial, sans-serif; line-height: 1.6; color: #333;'>" +
                "<div style='max-width: 600px; margin: 0 auto; padding: 20px;'>" +
                "<div style='background: linear-gradient(135deg, #3498db, #2980b9); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0;'>" +
                "<h1 style='margin: 0; font-size: 28px;'>🔄 Redistribution Request</h1>" +
                "</div>" +
                "<div style='background: #f8f9fa; padding: 30px; border-radius: 0 0 10px 10px;'>" +
                "<h2 style='color: #2c3e50; margin-top: 0;'>Dear " + hospitalName + ",</h2>" +
                "<p><strong>" + fromHospital + "</strong> has requested blood redistribution through the BloodFlowAI network.</p>" +
                "<div style='background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #3498db;'>" +
                "<h3 style='margin-top: 0; color: #2c3e50;'>Request Details:</h3>" +
                "<p><strong>Blood Type:</strong> " + bloodType + "</p>" +
                "<p><strong>Units Needed:</strong> " + units + "</p>" +
                "<p><strong>Urgency:</strong> " + urgency + "</p>" +
                "<p><strong>Requesting Hospital:</strong> " + fromHospital + "</p>" +
                "</div>" +
                "<div style='text-align: center; margin: 30px 0;'>" +
                "<a href='#' style='background: linear-gradient(135deg, #27ae60, #219a52); color: white; padding: 15px 30px; text-decoration: none; border-radius: 8px; font-weight: bold; display: inline-block; margin: 0 10px;'>Accept Request</a>" +
                "<a href='#' style='background: linear-gradient(135deg, #e74c3c, #c0392b); color: white; padding: 15px 30px; text-decoration: none; border-radius: 8px; font-weight: bold; display: inline-block; margin: 0 10px;'>Decline</a>" +
                "</div>" +
                "<p>This request was generated by BloodFlowAI's intelligent redistribution system.</p>" +
                "<p>Best regards,<br><strong>BloodFlowAI System</strong></p>" +
                "</div>" +
                "</div></body></html>";
    }
    
    /**
     * Build password reset email HTML
     */
    private String buildPasswordResetHtml(String hospitalName, String resetToken) {
        String resetLink = "http://localhost:8080/BloodFlowAI/reset-password?token=" + resetToken;
        
        return "<!DOCTYPE html>" +
                "<html><head><meta charset='UTF-8'><title>Password Reset - BloodFlowAI</title></head>" +
                "<body style='font-family: Arial, sans-serif; line-height: 1.6; color: #333;'>" +
                "<div style='max-width: 600px; margin: 0 auto; padding: 20px;'>" +
                "<div style='background: linear-gradient(135deg, #9b59b6, #8e44ad); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0;'>" +
                "<h1 style='margin: 0; font-size: 28px;'>🔑 Password Reset</h1>" +
                "</div>" +
                "<div style='background: #f8f9fa; padding: 30px; border-radius: 0 0 10px 10px;'>" +
                "<h2 style='color: #2c3e50; margin-top: 0;'>Dear " + hospitalName + ",</h2>" +
                "<p>You have requested to reset your BloodFlowAI account password.</p>" +
                "<div style='background: white; padding: 20px; border-radius: 8px; margin: 20px 0; text-align: center;'>" +
                "<p>Click the button below to reset your password:</p>" +
                "<a href='" + resetLink + "' style='background: linear-gradient(135deg, #e74c3c, #c0392b); color: white; padding: 15px 30px; text-decoration: none; border-radius: 8px; font-weight: bold; display: inline-block;'>Reset Password</a>" +
                "<p style='margin-top: 20px; font-size: 12px; color: #7f8c8d;'>This link will expire in 24 hours</p>" +
                "</div>" +
                "<p><strong>Security Notice:</strong> If you did not request this password reset, please ignore this email and contact support immediately.</p>" +
                "<p>Best regards,<br><strong>The BloodFlowAI Team</strong></p>" +
                "</div>" +
                "</div></body></html>";
    }
    
    /**
     * Shutdown the email service
     */
    public void shutdown() {
        if (emailExecutor != null && !emailExecutor.isShutdown()) {
            emailExecutor.shutdown();
            System.out.println("Email service shutdown completed.");
        }
    }
}