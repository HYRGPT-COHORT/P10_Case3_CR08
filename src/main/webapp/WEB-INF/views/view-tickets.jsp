<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="View Tickets" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <div class="dashboard-header no-print">
          <div>
            <h1 class="dashboard-header-title">Your Tickets</h1>
            <p class="dashboard-header-subtitle">
              Booking ID: <strong>#<c:out value="${param.bookingId}" default="${booking.bookingId}"/></strong>
            </p>
          </div>
          <div class="btn-actions">
            <button onclick="window.print()" class="btn btn-primary">Print Tickets</button>
            <a href="${pageContext.request.contextPath}/user/bookings" class="btn btn-secondary">Back to Bookings</a>
          </div>
        </div>
        
        <%-- Display messages --%>
        <c:if test="${not empty errorMessage}">
          <div class="alert alert-error no-print">${errorMessage}</div>
        </c:if>
        
        <%-- Flight Info Banner --%>
        <c:if test="${not empty booking}">
          <div class="flight-card mb-3">
            <div class="flight-card-route">
              <div class="flight-card-cities">
                <span>${booking.flight.source}</span>
                <span class="flight-card-arrow">&#8594;</span>
                <span>${booking.flight.destination}</span>
              </div>
              <div class="flight-card-number">Flight ${booking.flight.flightNumber}</div>
            </div>
            <div class="flight-card-time">
              <div class="flight-card-time-value">
                ${booking.journeyDate}
              </div>
              <div class="flight-card-time-label">Journey Date</div>
            </div>
          </div>
        </c:if>
        
        <%-- Tickets List --%>
        <c:choose>
          <c:when test="${not empty passengers}">
            <c:forEach var="ticket" items="${passengers}">
              <div class="ticket-card">
                <div class="ticket-header">
                  <div>
                    <div class="ticket-pnr">PNR Number</div>
                    <div class="ticket-pnr-value">${ticket.id}</div>
                  </div>
                  <span class="status-badge status-${ticket.status != null ? ticket.status.toLowerCase() : 'confirmed'}">
    					${ticket.status != null ? ticket.status : 'CONFIRMED'}
				  </span>
                </div>
                
                <div class="ticket-details">
                  <div class="ticket-field">
                    <div class="ticket-field-label">Passenger Name</div>
                    <div class="ticket-field-value">${ticket.name}</div>
                  </div>
                  <div class="ticket-field">
                    <div class="ticket-field-label">Age</div>
                    <div class="ticket-field-value">${ticket.age}</div>
                  </div>
                  <div class="ticket-field">
                    <div class="ticket-field-label">Gender</div>
                    <div class="ticket-field-value">${ticket.gender}</div>
                  </div>
                  
                  <div class="ticket-field">
                    <div class="ticket-field-label">Journey Date</div>
                    <div class="ticket-field-value">
                      ${booking.journeyDate}
                    </div>
                  </div>
                </div>
              </div>
            </c:forEach>
          </c:when>
          <c:otherwise>
            <div class="table-empty">
              <div class="table-empty-icon">&#127915;</div>
              <p class="table-empty-text">No tickets found</p>
              <p class="table-empty-subtext">Tickets will appear here once your booking is confirmed</p>
            </div>
          </c:otherwise>
        </c:choose>
        
        <div class="btn-actions mt-3 no-print">
          <a href="${pageContext.request.contextPath}/user/bookings" class="btn btn-secondary">Back to My Bookings</a>
          <a href="${pageContext.request.contextPath}/home" class="btn btn-outline-primary">Book Another Flight</a>
        </div>
        
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
