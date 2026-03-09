<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Terms of Service" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <div class="form-container form-wide">
          <h1>Terms of Service</h1>
          <p class="text-muted"><em>Last Updated: January 2025</em></p>
          
          <section style="margin-bottom: 30px;">
            <h2>1. Acceptance of Terms</h2>
            <p>
              By accessing and using the Flight Management System, you accept and agree to be 
              bound by these Terms of Service. If you do not agree, please do not use our service.
            </p>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>2. User Accounts</h2>
            <ul style="line-height: 1.8;">
              <li>You must provide accurate and complete information when creating an account</li>
              <li>You are responsible for maintaining the security of your account credentials</li>
              <li>You must notify us immediately of any unauthorized access</li>
              <li>One person or entity may not maintain multiple accounts</li>
            </ul>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>3. Bookings and Payments</h2>
            <ul style="line-height: 1.8;">
              <li><strong>Pricing:</strong> All prices are displayed in USD and subject to change</li>
              <li><strong>Payment:</strong> Full payment is required at the time of booking</li>
              <li><strong>Confirmation:</strong> Bookings are confirmed upon successful payment</li>
              <li><strong>Tickets:</strong> E-tickets will be sent to your registered email</li>
            </ul>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>4. Cancellations and Refunds</h2>
            <p>
              Cancellation and refund policies vary by airline and fare type. Please review 
              specific terms before booking. General guidelines:
            </p>
            <ul style="line-height: 1.8;">
              <li>Cancellations must be made through your account dashboard</li>
              <li>Refunds are processed according to airline policies</li>
              <li>Service fees may be non-refundable</li>
              <li>Processing time: 7-14 business days</li>
            </ul>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>5. User Conduct</h2>
            <p>You agree NOT to:</p>
            <ul style="line-height: 1.8;">
              <li>Use the service for any illegal purpose</li>
              <li>Make false or fraudulent bookings</li>
              <li>Attempt to gain unauthorized access to our systems</li>
              <li>Share your account with others</li>
              <li>Interfere with the proper functioning of the platform</li>
            </ul>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>6. Limitation of Liability</h2>
            <p>
              Flight Management System acts as an intermediary between you and airlines. We are 
              not responsible for:
            </p>
            <ul style="line-height: 1.8;">
              <li>Flight delays, cancellations, or schedule changes by airlines</li>
              <li>Airline service quality or baggage handling</li>
              <li>Travel restrictions or visa requirements</li>
              <li>Acts of God, weather, or other force majeure events</li>
            </ul>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>7. Intellectual Property</h2>
            <p>
              All content on this platform (logos, text, graphics, software) is owned by or 
              licensed to Flight Management System and protected by copyright and trademark laws.
            </p>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>8. Modifications to Terms</h2>
            <p>
              We reserve the right to modify these terms at any time. Continued use of the 
              service after changes constitutes acceptance of the new terms.
            </p>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>9. Governing Law</h2>
            <p>
              These terms are governed by the laws of the United States. Any disputes will be 
              resolved in the courts of [Your State/Jurisdiction].
            </p>
          </section>
          
          <section>
            <h2>10. Contact Information</h2>
            <p>
              Questions about these Terms of Service? Contact us at 
              <a href="mailto:legal@flightmanagement.com">legal@flightmanagement.com</a>
            </p>
          </section>
        </div>
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
