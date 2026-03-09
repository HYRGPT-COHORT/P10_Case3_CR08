<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="About Us" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <div class="form-container form-wide">
          <h1>About Us</h1>
          
          <section style="margin-bottom: 30px;">
            <h2>Who We Are</h2>
            <p>
              Flight Management System is a modern flight booking platform designed to make 
              air travel simple, convenient, and accessible. We connect travelers with airlines 
              across the globe, offering real-time flight availability, competitive pricing, 
              and seamless booking experiences.
            </p>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>Our Mission</h2>
            <p>
              To provide travelers with a reliable, user-friendly platform that simplifies 
              the flight booking process while ensuring security, transparency, and excellent 
              customer service.
            </p>
          </section>
          
          <section style="margin-bottom: 30px;">
            <h2>What We Offer</h2>
            <ul style="line-height: 1.8;">
              <li><strong>Real-Time Flight Search:</strong> Find and compare flights instantly</li>
              <li><strong>Secure Booking:</strong> Industry-standard security for all transactions</li>
              <li><strong>Easy Management:</strong> View, modify, or cancel bookings anytime</li>
              <li><strong>Customer Support:</strong> 24/7 assistance for all your travel needs</li>
            </ul>
          </section>
          
          <section>
            <h2>Why Choose Us</h2>
            <p>
              With years of experience in the travel industry, we understand what travelers 
              need. Our platform is built with cutting-edge technology to ensure fast, 
              reliable, and secure booking experiences. Whether you're traveling for business 
              or pleasure, we're here to make your journey smooth from start to finish.
            </p>
          </section>
        </div>
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
