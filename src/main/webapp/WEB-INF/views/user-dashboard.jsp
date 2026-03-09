<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="My Dashboard" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <%-- Welcome Section --%>
        <div class="welcome-section">
          <h1 class="welcome-title">Welcome Back<c:if test="${not empty sessionScope.loggedInUser}">, ${sessionScope.loggedInUser.email}</c:if>!</h1>
          <p class="welcome-subtitle">Manage your bookings and find new flights</p>
        </div>
        
        <%-- Display messages --%>
        <c:if test="${not empty successMessage}">
          <div class="alert alert-success">${successMessage}</div>
        </c:if>
        <c:if test="${not empty errorMessage}">
          <div class="alert alert-error">${errorMessage}</div>
        </c:if>
        
        <%-- Stats Cards --%>
        <div class="stats-grid">
          <div class="stat-card">
            <div class="stat-icon stat-icon-primary">&#128203;</div>
            <div class="stat-details">
              <div class="stat-value">${totalBookings != null ? totalBookings : '0'}</div>
              <div class="stat-label">My Bookings</div>
            </div>
          </div>
          <div class="stat-card">
            <div class="stat-icon stat-icon-success">&#9992;</div>
            <div class="stat-details">
              <div class="stat-value">${upcomingTrips != null ? upcomingTrips : '0'}</div>
              <div class="stat-label">Upcoming Trips</div>
            </div>
          </div>
          <div class="stat-card">
            <div class="stat-icon stat-icon-warning">&#127919;</div>
            <div class="stat-details">
              <div class="stat-value">${completedTrips != null ? completedTrips : '0'}</div>
              <div class="stat-label">Completed Trips</div>
            </div>
          </div>
        </div>
        
        <%-- Quick Actions --%>
        <div class="dashboard-panel">
          <div class="panel-header">
            <h3 class="panel-title">Quick Actions</h3>
          </div>
          <div class="panel-body">
            <div class="quick-actions">
              <a href="${pageContext.request.contextPath}/home" class="quick-action">
                <span class="quick-action-icon">&#128269;</span>
                <span class="quick-action-label">Search Flights</span>
              </a>
              <a href="${pageContext.request.contextPath}/user/bookings" class="quick-action">
                <span class="quick-action-icon">&#128203;</span>
                <span class="quick-action-label">My Bookings</span>
              </a>
              <a href="#" class="quick-action">
                <span class="quick-action-icon">&#128100;</span>
                <span class="quick-action-label">My Profile</span>
              </a>
            </div>
          </div>
        </div>
        
        <%-- Upcoming Bookings Panel --%>
        <div class="dashboard-panel">
          <div class="panel-header">
            <h3 class="panel-title">Upcoming Bookings</h3>
            <a href="${pageContext.request.contextPath}/user/bookings" class="btn btn-sm btn-outline-primary">View All</a>
          </div>
          <div class="panel-body">
            <c:choose>
              <c:when test="${not empty upcomingBookings}">
                <div class="table-responsive">
                  <table class="table">
                    <thead>
                      <tr>
                        <th>Booking ID</th>
                        <th>Flight</th>
                        <th>Route</th>
                        <th>Journey Date</th>
                        <th>Seats</th>
                        <th>Status</th>
                        <th>Action</th>
                      </tr>
                    </thead>
                    <tbody>
                      <c:forEach var="booking" items="${upcomingBookings}">
                        <tr>
                          <td>${booking.bookingId}</td>
                          <td>${booking.flight.flightNumber}</td>
                          <td>${booking.flight.source} &rarr; ${booking.flight.destination}</td>
                          <td>${booking.journeyDate}</td>
                          <td>${booking.numberOfPassengers}</td>
                          <td>
                            <span class="status-badge status-${booking.status.toLowerCase()}">${booking.status}</span>
                          </td>
                          <td class="table-actions">
                            <a href="${pageContext.request.contextPath}/user/tickets?bookingId=${booking.bookingId}" 
                               class="btn btn-sm btn-outline-primary">View Ticket</a>
                          </td>
                        </tr>
                      </c:forEach>
                    </tbody>
                  </table>
                </div>
              </c:when>
              <c:otherwise>
                <div class="table-empty">
                  <div class="table-empty-icon">&#9992;</div>
                  <p class="table-empty-text">No upcoming bookings</p>
                  <p class="table-empty-subtext">Start by searching for flights</p>
                  <a href="${pageContext.request.contextPath}/home" class="btn btn-primary mt-2">Search Flights</a>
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
