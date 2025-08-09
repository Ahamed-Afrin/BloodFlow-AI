<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>NGO Registration - BloodFlowAI</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; }
        .content-card { background: rgba(255,255,255,0.95); border-radius: 15px; padding: 2rem; margin: 1rem 0; }
    </style>
</head>
<body>
    <div class="container">
        <div class="row align-items-center mb-4">
            <div class="col">
                <h1 class="text-white"><i class="fas fa-hand-holding-heart me-2"></i>NGO Registration Form</h1>
            </div>
            <div class="col-auto">
                <a href="index.jsp" class="btn btn-outline-light">
                    <i class="fas fa-arrow-left me-2"></i>Back to Dashboard
                </a>
            </div>
        </div>

        <div class="content-card">
            <h3><i class="fas fa-user-plus me-2"></i>Register Your NGO</h3>
            <form action="ngoRegistrationServlet" method="post" class="row g-3">
                <div class="col-md-6">
                    <label class="form-label">NGO Name:</label>
                    <input type="text" name="ngoName" class="form-control" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Contact Person:</label>
                    <input type="text" name="contactPerson" class="form-control" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Email:</label>
                    <input type="email" name="email" class="form-control" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Phone Number:</label>
                    <input type="tel" name="phone" class="form-control" required>
                </div>
                <div class="col-12">
                    <label class="form-label">Address:</label>
                    <textarea name="address" class="form-control" rows="3" required></textarea>
                </div>
                <div class="col-12">
                    <label class="form-label">Mission Description:</label>
                    <textarea name="mission" class="form-control" rows="4" required></textarea>
                </div>
                <div class="col-12">
                    <button type="submit" class="btn btn-primary">
                        <i class="fas fa-paper-plane me-2"></i>Submit Registration
                    </button>
                </div>
            </form>
        </div>
    </div>
</body>
</html>