<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="All Bookings" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <div class="dashboard-header">
          <div>
            <h1 class="dashboard-header-title">All Bookings</h1>
            <p class="dashboard-header-subtitle">View and manage all flight bookings</p>
          </div>
          <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-secondary">Back to Dashboard</a>
        </div>
        
        <%-- Display messages --%>
        <c:if test="${not empty successMessage}">
          <div class="alert alert-success">${successMessage}</div>
        </c:if>
        <c:if test="${not empty errorMessage}">
          <div class="alert alert-error">${errorMessage}</div>
        </c:if>
        
        <%-- All Bookings Table --%>
        <div class="dashboard-panel">
          <div class="panel-header">
            <h3 class="panel-title">Bookings List</h3>
            <span class="text-muted">${bookings != null ? bookings.size() : 0} total bookings</span>
          </div>
          <div class="panel-body">
            <c:choose>
              <c:when test="${not empty bookings}">
                <div class="table-responsive">
                  <table class="table table-striped">
                    <thead>
                      <tr>
                        <th>Booking ID</th>
                        <th>User ID</th>
                        <th>Flight ID</th>
                        <th>Journey Date</th>
                        <th>Passengers</th>
                        <th>Total Amount</th>
                        <th>Booking Date</th>
                        <th>Status</th>
                      </tr>
                    </thead>
                    <tbody>
                      <c:forEach var="booking" items="${bookings}">
                        <tr>
                          <td><strong>#${booking.bookingId}</strong></td>
                          <td>User ${booking.user.email}</td>
                          <td>Flight #${booking.flight.flightNumber}</td>
                          <td>${booking.journeyDate}</td>
                          <td>${booking.numberOfPassengers}</td>
                          <td>$<fmt:formatNumber value="${booking.totalAmount}" pattern="#,##0.00"/></td>
                          <td>${booking.bookingDate}</td>
                          <td>
                            <span class="status-badge status-${booking.status.toLowerCase()}">${booking.status}</span>
                          </td>
                        </tr>
                      </c:forEach>
                    </tbody>
                  </table>
                </div>
              </c:when>
              <c:otherwise>
                <div class="table-empty">
                  <div class="table-empty-icon">&#128203;</div>
                  <p class="table-empty-text">No bookings found</p>
                  <p class="table-empty-subtext">Bookings will appear here when customers make reservations</p>
                </div>
              </c:otherwise>
            </c:choose>
          </div>
        </div>
        
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
