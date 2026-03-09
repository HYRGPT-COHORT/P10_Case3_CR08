<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Booking Confirmed" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <div class="form-container form-wide">
          <div class="card text-center">
            <%-- Success Icon --%>
            <div style="font-size: 4rem; color: var(--color-success); margin-bottom: 1rem;">&#10004;</div>
            
            <h2 class="text-success">Booking Confirmed!</h2>
            <p class="text-muted">Your flight has been successfully booked.</p>
            
            <%-- Booking Summary --%>
            <div class="card mt-3" style="background-color: var(--color-gray-50);">
              <h4>Booking Summary</h4>
              <div class="row mt-2">
                <div class="col-6">
                  <p><strong>Booking ID:</strong></p>
                  <p class="text-primary" style="font-size: 1.5rem; font-weight: bold;">
                    #${booking.bookingId}
                  </p>
                </div>
                <div class="col-6">
                  <p><strong>Status:</strong></p>
                  <span class="status-badge status-confirmed">CONFIRMED</span>
                </div>
              </div>
              
              <hr style="margin: 1rem 0; border-color: var(--color-gray-200);">
              
              <div class="row">
                <div class="col-4">
                  <p class="text-muted mb-0">Flight</p>
                  <p><strong>${booking.flight.flightNumber}</strong></p>
                </div>
                <div class="col-4">
                  <p class="text-muted mb-0">Journey Date</p>
                  <p><strong>${formattedJourneyDate}</strong></p>
                </div>
                <div class="col-4">
                  <p class="text-muted mb-0">Passengers</p>
                  <p><strong>${booking.numberOfPassengers}</strong></p>
                </div>
              </div>
              
              <div class="row mt-2">
                <div class="col-12">
                  <p class="text-muted mb-0">Route</p>
                  <p><strong>${booking.flight.source} &rarr; ${booking.flight.destination}</strong></p>
                </div>
              </div>
              
              <div class="mt-2" style="padding-top: 1rem; border-top: 1px solid var(--color-gray-200);">
                <p class="text-muted mb-0">Total Amount Paid</p>
                <p class="text-success" style="font-size: 1.75rem; font-weight: bold;">
                  $<fmt:formatNumber value="${booking.totalAmount}" pattern="#,##0.00"/>
                </p>
              </div>
            </div>
            
            <%-- Passenger Details --%>
            <c:if test="${not empty passengers}">
              <div class="card mt-3" style="background-color: var(--color-gray-50);">
                <h4>Passenger Details</h4>
                <div class="table-responsive">
                  <table class="table">
                    <thead>
                      <tr>
                        <th>#</th>
                        <th>Name</th>
                        <th>Age</th>
                        <th>Gender</th>
                      </tr>
                    </thead>
                    <tbody>
                      <c:forEach var="passenger" items="${passengers}" varStatus="status">
                        <tr>
                          <td>${status.index + 1}</td>
                          <td>${passenger.name}</td>
                          <td>${passenger.age}</td>
                          <td>${passenger.gender}</td>
                        </tr>
                      </c:forEach>
                    </tbody>
                  </table>
                </div>
              </div>
            </c:if>
            
            <%-- Next Steps --%>
            <div class="mt-3">
              <h4>What's Next?</h4>
              <ul class="text-left" style="display: inline-block; text-align: left;">
                <li>View and download your tickets</li>
                <li>Check your email for confirmation</li>
                <li>Arrive at the airport 2 hours before departure</li>
              </ul>
            </div>
            
            <%-- Action Buttons --%>
            <div class="btn-actions centered mt-3">
              <a href="${pageContext.request.contextPath}/user/tickets?bookingId=${booking.bookingId}" 
                 class="btn btn-primary btn-lg">View Tickets</a>
              <a href="${pageContext.request.contextPath}/user/bookings" class="btn btn-outline-primary btn-lg">My Bookings</a>
              <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary btn-lg">Back to Home</a>
            </div>
          </div>
        </div>
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
