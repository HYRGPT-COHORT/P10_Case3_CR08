<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Contact Us" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <div class="form-container form-wide">
          <h1>Contact Us</h1>
          
          <section style="margin-bottom: 30px;">
            <h2>Get in Touch</h2>
            <p>
              Have questions or need assistance? We're here to help! Reach out to us through 
              any of the channels below, and our team will get back to you as soon as possible.
            </p>
          </section>
          
          <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 30px; margin: 30px 0;">
            <div class="card">
              <h3>📧 Email Support</h3>
              <p><a href="mailto:support@flightmanagement.com">support@flightmanagement.com</a></p>
              <p class="text-muted">Response time: 24 hours</p>
            </div>
            
            <div class="card">
              <h3>📞 Phone Support</h3>
              <p><strong>1-800-FLY-MGMT</strong></p>
              <p class="text-muted">Available 24/7</p>
            </div>
            
            <div class="card">
              <h3>📍 Office Location</h3>
              <p>123 Aviation Way<br>
                 Sky Harbor, ST 12345<br>
                 United States</p>
            </div>
          </div>
          
          <section style="margin-top: 40px;">
            <h2>Frequently Asked Questions</h2>
            <p>
              Before reaching out, check our FAQ section for quick answers 
              to common questions about bookings, cancellations, payments, and more.
            </p>
          </section>
          
          <div class="card" style="margin-top: 30px; background-color: var(--color-info-light);">
            <h3>💡 Quick Tip</h3>
            <p style="margin: 0;">
              Have your booking reference number ready when contacting support for faster assistance!
            </p>
          </div>
        </div>
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
