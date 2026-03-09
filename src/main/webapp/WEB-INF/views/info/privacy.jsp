<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Privacy Policy" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <div class="form-container form-wide">
          <h1>Privacy Policy</h1>
          <p class="text-muted"><em>Last Updated: January 2025</em></p>
          
          <section style="margin-bottom: 30px;">
            <h2>1. Information We Collect</h2>
            <p>When you use our Flight Management System, we collect:</p>
            <ul style="line-height: 1.8;">
              <li><strong>Personal Information:</strong> Name, email, phone number, and address</li>
              <li><strong>Booking Information:</strong> Flight preferences, travel dates, passenger details</li>
              <li><strong>Payment Information:</strong> Credit card details (encrypted and securely processed)</li>
              <li><strong>Usage Data:</strong> How you interact with our platform (cookies, analytics)</li>
            </ul>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>2. How We Use Your Information</h2>
            <p>Your information is used to:</p>
            <ul style="line-height: 1.8;">
              <li>Process and manage your flight bookings</li>
              <li>Send booking confirmations and travel updates</li>
              <li>Provide customer support</li>
              <li>Improve our services and user experience</li>
              <li>Comply with legal obligations</li>
            </ul>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>3. Information Sharing</h2>
            <p>
              We <strong>do not sell</strong> your personal information. We may share your data with:
            </p>
            <ul style="line-height: 1.8;">
              <li><strong>Airlines:</strong> To process your bookings</li>
              <li><strong>Payment Processors:</strong> To complete transactions securely</li>
              <li><strong>Service Providers:</strong> Who help operate our platform</li>
              <li><strong>Legal Authorities:</strong> When required by law</li>
            </ul>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>4. Data Security</h2>
            <p>
              We implement industry-standard security measures including encryption, secure 
              servers, and regular security audits to protect your personal information.
            </p>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>5. Your Rights</h2>
            <p>You have the right to:</p>
            <ul style="line-height: 1.8;">
              <li>Access your personal data</li>
              <li>Request corrections to your information</li>
              <li>Delete your account and associated data</li>
              <li>Opt-out of marketing communications</li>
            </ul>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>6. Cookies</h2>
            <p>
              We use cookies to enhance your browsing experience, analyze site traffic, and 
              personalize content. You can control cookie preferences in your browser settings.
            </p>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>7. Children's Privacy</h2>
            <p>
              Our service is not intended for users under 13 years of age. We do not knowingly 
              collect information from children.
            </p>
          </section>
          
          <section>
            <h2>8. Contact Us</h2>
            <p>
              Questions about this Privacy Policy? Contact us at 
              <a href="mailto:privacy@flightmanagement.com">privacy@flightmanagement.com</a>
            </p>
          </section>
        </div>
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
