<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<!DOCTYPE html>
<html lang="en">
<head>
<c:set var="pageTitle" value="Admin Dashboard" scope="request" />
<jsp:include page="/WEB-INF/views/includes/head.jsp" />
</head>
<body>
	<div class="page-wrapper">
		<jsp:include page="/WEB-INF/views/includes/header.jsp" />

		<main class="main-content">
			<div class="container">
				<%-- Welcome Section --%>
				<div class="welcome-section">
					<div class="d-flex justify-between align-center">
						<div>
							<h1 class="welcome-title">Admin Dashboard</h1>
							<p class="welcome-subtitle">Manage flights, view bookings,
								and monitor system activity</p>
						</div>
						<span class="admin-badge">Admin</span>
					</div>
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
						<div class="stat-icon stat-icon-primary">&#9992;</div>
						<div class="stat-details">
							<div class="stat-value">${totalFlights != null ? totalFlights : '0'}</div>
							<div class="stat-label">Total Flights</div>
						</div>
					</div>
					<div class="stat-card">
						<div class="stat-icon stat-icon-success">&#128203;</div>
						<div class="stat-details">
							<div class="stat-value">${totalBookings != null ? totalBookings : '0'}</div>
							<div class="stat-label">Total Bookings</div>
						</div>
					</div>
					<div class="stat-card">
						<div class="stat-icon stat-icon-warning">&#128100;</div>
						<div class="stat-details">
							<div class="stat-value">${totalUsers != null ? totalUsers : '0'}</div>
							<div class="stat-label">Registered Users</div>
						</div>
					</div>
					<div class="stat-card">
						<div class="stat-icon stat-icon-danger">&#128176;</div>
						<div class="stat-details">
							<div class="stat-value">
								$
								<fmt:formatNumber
									value="${totalRevenue != null ? totalRevenue : 0}"
									pattern="#,##0.00" />
							</div>
							<div class="stat-label">Total Revenue</div>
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
							<a href="${pageContext.request.contextPath}/admin/flights/add"
								class="quick-action"> <span class="quick-action-icon">&#10133;</span>
								<span class="quick-action-label">Add Flight</span>
							</a> <a href="${pageContext.request.contextPath}/admin/flights/view"
								class="quick-action"> <span class="quick-action-icon">&#128203;</span>
								<span class="quick-action-label">View Flights</span>
							</a> <a href="${pageContext.request.contextPath}/admin/bookings"
								class="quick-action"> <span class="quick-action-icon">&#128196;</span>
								<span class="quick-action-label">All Bookings</span>
							</a> <a href="${pageContext.request.contextPath}/home"
								class="quick-action"> <span class="quick-action-icon">&#127968;</span>
								<span class="quick-action-label">Back to Home</span>
							</a>
						</div>
					</div>
				</div>

				<%-- Recent Bookings Panel --%>
				<div class="dashboard-panel">
					<div class="panel-header">
						<h3 class="panel-title">Recent Bookings</h3>
						<a href="${pageContext.request.contextPath}/admin/bookings"
							class="btn btn-sm btn-outline-primary">View All</a>
					</div>
					<div class="panel-body">
						<c:choose>
							<c:when test="${not empty recentBookings}">
								<div class="table-responsive">
									<table class="table">
										<thead>
											<tr>
												<th>Booking ID</th>
												<th>User</th>
												<th>Flight</th>
												<th>Date</th>
												<th>Seats</th>
												<th>Status</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="booking" items="${recentBookings}">
												<tr>
													<td>#${booking.bookingId}</td>
													<td>${userEmails[booking.bookingId]}</td>
													<td>${flightNumbers[booking.bookingId]}</td>
													<td>${booking.journeyDate}</td>
													<td>${booking.numberOfPassengers}</td>
													<td><span
														class="status-badge status-${booking.status.toLowerCase()}">${booking.status}</span>
													</td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</c:when>
							<c:otherwise>
								<div class="table-empty">
									<p class="table-empty-text">No recent bookings</p>
									<p class="table-empty-subtext">Bookings will appear here
										when customers make reservations</p>
								</div>
							</c:otherwise>
						</c:choose>
					</div>
				</div>

			</div>
		</main>

		<jsp:include page="/WEB-INF/views/includes/footer.jsp" />
	</div>
</body>
</html>