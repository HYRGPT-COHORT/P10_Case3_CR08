<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <c:set var="pageTitle" value="Passenger Details" scope="request"/>
    <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
    <div class="page-wrapper">
        <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
        
        <main class="main-content">
            <div class="container">
                <div class="page-header">
                    <h1>Enter Passenger Details</h1>
                    <p>Please provide information for all ${passengerCount} passenger(s)</p>
                </div>

                <!-- Flight Summary -->
                <div class="flight-summary-card">
                    <h3>Flight Details</h3>
                    <p><strong>Flight:</strong> ${flight.flightNumber}</p>
                    <p><strong>Route:</strong> ${flight.source} → ${flight.destination}</p>
                    <p><strong>Date:</strong> ${travelDate}</p>
                    <p><strong>Passengers:</strong> ${passengerCount}</p>
                    <p><strong>Total Price:</strong> $<fmt:formatNumber value="${flight.price_per_seat * passengerCount}" pattern="#,##0.00"/></p>
                </div>

                <!-- Passenger Form -->
              	<form action="${pageContext.request.contextPath}/booking/confirm" method="post">
    <input type="hidden" name="flightId" value="${flight.id}">
    <input type="hidden" name="passengerCount" value="${passengerCount}">
    <input type="hidden" name="travelDate" value="${travelDate}">
    
    <c:forEach var="i" begin="0" end="${passengerCount - 1}">
        <div class="dashboard-panel">
            <div class="panel-header">
                <h3 class="panel-title">Passenger ${i + 1}</h3>
            </div>
            <div class="panel-body">
                <div class="form-row">
                    <div class="form-group">
                        <label class="form-label required">Full Name</label>
                        <input type="text" 
                               class="form-control" 
                               name="passengerNames[]" 
                               placeholder="Enter full name"
                               required>
                    </div>
                    <div class="form-group">
                        <label class="form-label required">Age</label>
                        <input type="number" 
                               class="form-control" 
                               name="passengerAges[]" 
                               placeholder="Age"
                               min="1" 
                               max="120"
                               required>
                    </div>
                    <div class="form-group">
                        <label class="form-label required">Gender</label>
                        <select class="form-control" 
                                name="passengerGenders[]" 
                                required>
                            <option value="">Select Gender</option>
                            <option value="Male">Male</option>
                            <option value="Female">Female</option>
                            <option value="Other">Other</option>
                        </select>
                    </div>
                </div>
            </div>
        </div>
    </c:forEach>

    <div class="btn-actions">
        <a href="${pageContext.request.contextPath}/booking/search" class="btn btn-secondary btn-lg">Back to Search</a>
        <button type="submit" class="btn btn-primary btn-lg">Confirm Booking</button>
    </div>
</form>
            </div>
        </main>

        <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
    </div>
</body>
</html>
