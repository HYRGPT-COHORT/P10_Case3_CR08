<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<!DOCTYPE html>
<html lang="en">
<head>
<c:set var="pageTitle" value="View Flights" scope="request" />
<jsp:include page="/WEB-INF/views/includes/head.jsp" />
</head>
<body>
	<div class="page-wrapper">
		<jsp:include page="/WEB-INF/views/includes/header.jsp" />

		<main class="main-content">
			<div class="container">
				<div class="dashboard-header">
					<div>
						<h1 class="dashboard-header-title">Manage Flights</h1>
						<p class="dashboard-header-subtitle">View and manage all
							flights in the system</p>
					</div>
					<a href="${pageContext.request.contextPath}/admin/flights/add"
						class="btn btn-primary">+ Add New Flight</a>
				</div>

				<%-- Display messages --%>
				<c:if test="${not empty successMessage}">
					<div class="alert alert-success">${successMessage}</div>
				</c:if>
				<c:if test="${not empty errorMessage}">
					<div class="alert alert-error">${errorMessage}</div>
				</c:if>

				<%-- Upcoming Flights --%>
				<div class="dashboard-panel">
					<div class="panel-header">
						<h3 class="panel-title">Upcoming Flights</h3>
						<span class="text-muted">${upcomingFlights != null ? upcomingFlights.size() : 0}
							flights</span>
					</div>
					<div class="panel-body">
						<c:choose>
							<c:when test="${not empty upcomingFlights}">
								<div class="table-responsive">
									<table class="table table-striped">
										<thead>
											<tr>
												<th>Flight #</th>
												<th>Route</th>
												<th>Departure</th>
												<th>Arrival</th>
												<th>Capacity</th>
												<th>Price</th>
												<th>Actions</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="flight" items="${upcomingFlights}">
												<tr>
													<td><strong>${flight.flightNumber}</strong></td>
													<td>${flight.source}&rarr; ${flight.destination}</td>
													<td>${flight.departure_time}</td>
													<td>${flight.arrival_time}</td>
													<td><c:choose>
															<c:when test="${flight.available_seats > 10}">
																<span class="seats-badge seats-badge-available">${flight.available_seats}
																	seats</span>
															</c:when>
															<c:when test="${flight.available_seats > 0}">
																<span class="seats-badge seats-badge-limited">${flight.available_seats}
																	seats</span>
															</c:when>
															<c:otherwise>
																<span class="seats-badge seats-badge-full">Full</span>
															</c:otherwise>
														</c:choose></td>
													<td>$<fmt:formatNumber
															value="${flight.price_per_seat}" pattern="#,##0.00" /></td>
													<td class="table-actions"><a
														href="${pageContext.request.contextPath}/admin/flights/edit/${flight.id}"
														class="btn btn-sm btn-outline-primary">Edit</a>
														<form
															action="${pageContext.request.contextPath}/admin/flights/delete/${flight.id}"
															method="post" style="display: inline;">
															<button type="submit"
																class="btn btn-sm btn-outline-danger"
																onclick="return confirm('Are you sure you want to delete flight ${flight.flightNumber}?');">
																Delete</button>
														</form></td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</c:when>
							<c:otherwise>
								<div class="table-empty">
									<div class="table-empty-icon">&#9992;</div>
									<p class="table-empty-text">No upcoming flights</p>
									<p class="table-empty-subtext">Add new flights to get
										started</p>
								</div>
							</c:otherwise>
						</c:choose>
					</div>
				</div>

				<%-- Completed Flights --%>
				<div class="dashboard-panel">
					<div class="panel-header">
						<h3 class="panel-title">Completed Flights</h3>
						<span class="text-muted">${completedFlights != null ? completedFlights.size() : 0}
							flights</span>
					</div>
					<div class="panel-body">
						<c:choose>
							<c:when test="${not empty completedFlights}">
								<div class="table-responsive">
									<table class="table table-striped">
										<thead>
											<tr>
												<th>Flight #</th>
												<th>Route</th>
												<th>Departure</th>
												<th>Arrival</th>
												<th>Capacity</th>
												<th>Price</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="flight" items="${completedFlights}">
												<tr>
													<td><strong>${flight.flightNumber}</strong></td>
													<td>${flight.source}&rarr; ${flight.destination}</td>
													<td>${flight.departure_time}</td>
													<td>${flight.arrival_time}</td>
													<td>${flight.available_seats}seats</td>
													<td>$<fmt:formatNumber
															value="${flight.price_per_seat}" pattern="#,##0.00" /></td>
												</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</c:when>
							<c:otherwise>
								<div class="table-empty">
									<p class="table-empty-text">No completed flights yet</p>
								</div>
							</c:otherwise>
						</c:choose>
					</div>
				</div>

				<div class="btn-actions">
					<a href="${pageContext.request.contextPath}/admin/dashboard"
						class="btn btn-secondary">Back to Dashboard</a>
				</div>

			</div>
		</main>

		<jsp:include page="/WEB-INF/views/includes/footer.jsp" />
	</div>
</body>
</html>