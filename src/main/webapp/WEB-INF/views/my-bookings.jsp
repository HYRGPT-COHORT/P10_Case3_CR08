<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<!DOCTYPE html>
<html lang="en">
<head>
<c:set var="pageTitle" value="My Bookings" scope="request" />
<jsp:include page="/WEB-INF/views/includes/head.jsp" />
</head>
<body>
	<div class="page-wrapper">
		<jsp:include page="/WEB-INF/views/includes/header.jsp" />

		<main class="main-content">
			<div class="container">
				<div class="dashboard-header">
					<div>
						<h1 class="dashboard-header-title">My Bookings</h1>
						<p class="dashboard-header-subtitle">View and manage your
							flight reservations</p>
					</div>
					<a href="${pageContext.request.contextPath}/home"
						class="btn btn-primary">Book New Flight</a>
				</div>

				<%-- Display messages --%>
				<c:if test="${not empty successMessage}">
					<div class="alert alert-success">${successMessage}</div>
				</c:if>
				<c:if test="${not empty errorMessage}">
					<div class="alert alert-error">${errorMessage}</div>
				</c:if>

				<%-- Bookings Table --%>
				<div class="table-container">
					<c:choose>
						<c:when test="${not empty bookings}">
							<div class="table-responsive">
								<table class="table booking-table">
									<thead>
										<tr>
											<th>Booking ID</th>
											<th>Flight</th>
											<th>Route</th>
											<th>Journey Date</th>
											<th>Seats</th>
											<th>Total Price</th>
											<th>Status</th>
											<th>Actions</th>
										</tr>
									</thead>
									<tbody>
									<c:forEach var="booking" items="${bookings}">
										<tr>
											<td><strong>#${booking.bookingId}</strong></td>
											<td>${booking.flight.id}</td>
											<td>${booking.flight.source}&rarr;
												${booking.flight.destination}</td>
											<td>${booking.journeyDate}</td>
											<td>${booking.numberOfPassengers}</td>
											<td class="text-success"><strong>$<fmt:formatNumber
														value="${booking.totalAmount}" pattern="#,##0.00" /></strong></td>
											<td><c:choose>
													<c:when test="${booking.status == 'CONFIRMED'}">
														<span class="status-badge status-confirmed">${booking.status}</span>
													</c:when>
													<c:when test="${booking.status == 'PENDING'}">
														<span class="status-badge status-pending">${booking.status}</span>
													</c:when>
													<c:when test="${booking.status == 'CANCELLED'}">
														<span class="status-badge status-cancelled">${booking.status}</span>
													</c:when>
													<c:otherwise>
														<span class="status-badge status-completed">${booking.status}</span>
													</c:otherwise>
												</c:choose></td>
											<td class="table-actions"><a
												href="${pageContext.request.contextPath}/user/tickets?bookingId=${booking.bookingId}"
												class="btn btn-sm btn-outline-primary">View Tickets</a> <c:if
													test="${booking.status == 'CONFIRMED'}">
													<form
														action="${pageContext.request.contextPath}/booking/cancel"
														method="post" style="display: inline;">
														<input type="hidden" name="bookingId"
															value="${booking.bookingId}" />
														<button type="submit"
															class="btn btn-sm btn-outline-danger"
															onclick="return confirm('Are you sure you want to cancel this booking?');">
															Cancel</button>
													</form>
												</c:if></td>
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
								<p class="table-empty-subtext">Start by searching and
									booking a flight</p>
								<a href="${pageContext.request.contextPath}/home"
									class="btn btn-primary mt-2">Search Flights</a>
							</div>
						</c:otherwise>
					</c:choose>
				</div>

				<div class="btn-actions mt-3">
					<a href="${pageContext.request.contextPath}/user/dashboard"
						class="btn btn-secondary">Back to Dashboard</a>
				</div>

			</div>
		</main>

		<jsp:include page="/WEB-INF/views/includes/footer.jsp" />
	</div>
</body>
</html>
