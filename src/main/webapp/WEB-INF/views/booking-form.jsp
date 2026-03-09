<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Book Flight" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <div class="form-container form-wide">
          <div class="card">
            <div class="card-header">
              <h2 class="card-title">Book Your Flight</h2>
              <p class="card-subtitle">Complete the booking details below</p>
            </div>
            
            <%-- Display messages --%>
            <c:if test="${not empty errorMessage}">
              <div class="alert alert-error">${errorMessage}</div>
            </c:if>
            
            <%-- Flight Details Summary --%>
            <c:if test="${not empty flight}">
              <div class="flight-card mb-3">
                <div class="flight-card-route">
                  <div class="flight-card-cities">
                    <span>${flight.source}</span>
                    <span class="flight-card-arrow">&#8594;</span>
                    <span>${flight.destination}</span>
                  </div>
                  <div class="flight-card-number">Flight ${flight.flightNumber}</div>
                </div>
                <div class="flight-card-time">
                  <div class="flight-card-time-value">
                   ${flight.departure_time}
                  </div>
                  <div class="flight-card-time-label">Departure</div>
                </div>
                <div class="flight-card-duration">
                  <div class="flight-card-duration-line"></div>
                </div>
                <div class="flight-card-time">
                  <div class="flight-card-time-value">
                    ${flight.arrival_time}
                  </div>
                  <div class="flight-card-time-label">Arrival</div>
                </div>
                <div class="flight-card-price">
                  <div class="flight-card-price-value">
                    $<fmt:formatNumber value="${flight.price_per_seat}" pattern="#,##0.00"/>
                  </div>
                  <div class="flight-card-price-label">per seat</div>
                </div>
              </div>
            </c:if>
            
            <%-- ✅ UPDATED: Spring form with BookingFormDTO --%>
            <form:form method="post" 
                       action="${pageContext.request.contextPath}/booking/passengers"
                       modelAttribute="bookingFormDTO">
              
              <form:hidden path="flightId"/>
              
              <div class="form-row">
                <div class="form-group">
                  <label class="form-label required" for="journeyDate">Journey Date</label>
                  <form:input path="journeyDate" 
                             type="date" 
                             class="form-control" 
                             id="journeyDate" 
                             required="true"/>
                  <form:errors path="journeyDate" cssClass="form-error"/>
                </div>
                
                <div class="form-group">
                  <label class="form-label required" for="passengerCount">Number of Passengers</label>
                  <form:input path="passengerCount" 
                             type="number" 
                             class="form-control" 
                             id="passengerCount" 
                             min="1" 
                             max="10" 
                             required="true"/>
                  <form:errors path="passengerCount" cssClass="form-error"/>
                  <span class="form-help">Maximum 10 passengers per booking</span>
                </div>
              </div>
              
              <div class="btn-actions mt-3">
                <button type="submit" class="btn btn-primary btn-lg">Continue to Add Passengers</button>
                <a href="${pageContext.request.contextPath}/flight/home" class="btn btn-secondary btn-lg">Back to Search</a>
              </div>
            </form:form>
          </div>
        </div>
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
