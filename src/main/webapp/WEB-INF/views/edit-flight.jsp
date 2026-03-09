<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Edit Flight" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <div class="page-header">
          <h1>Edit Flight</h1>
          <p>Update flight details for ${flight.flightNumber}</p>
        </div>

        <%-- Display messages --%>
        <c:if test="${not empty errorMessage}">
          <div class="alert alert-error">${errorMessage}</div>
        </c:if>

        <div class="form-container">
          <form method="post" action="${pageContext.request.contextPath}/admin/flights/edit/${flight.id}">
            
            <div class="form-row">
              <div class="form-group">
                <label class="form-label required" for="flightNumber">Flight Number</label>
                <input type="text" class="form-control" id="flightNumber" name="flightNumber" 
                       value="${flight.flightNumber}" required>
              </div>
            </div>

            <div class="form-row">
              <div class="form-group">
                <label class="form-label required" for="source">Departure City</label>
                <input type="text" class="form-control" id="source" name="source" 
                       value="${flight.source}" required>
              </div>
              <div class="form-group">
                <label class="form-label required" for="destination">Arrival City</label>
                <input type="text" class="form-control" id="destination" name="destination" 
                       value="${flight.destination}" required>
              </div>
            </div>

            <div class="form-row">
              <div class="form-group">
                <label class="form-label required" for="departureTime">Departure Date & Time</label>
                <input type="datetime-local" class="form-control" id="departureTime" name="departureTime" 
                       value="<fmt:formatDate value='${flight.departure_time}' pattern='yyyy-MM-dd\THH:mm'/>" required>
              </div>
              <div class="form-group">
                <label class="form-label required" for="arrivalTime">Arrival Date & Time</label>
                <input type="datetime-local" class="form-control" id="arrivalTime" name="arrivalTime" 
                       value="<fmt:formatDate value='${flight.arrival_time}' pattern='yyyy-MM-dd\THH:mm'/>" required>
              </div>
            </div>

            <div class="form-row">
              <div class="form-group">
                <label class="form-label required" for="capacity">Total Capacity</label>
                <input type="number" class="form-control" id="capacity" name="capacity" 
                       value="${flight.capacity}" min="1" required>
              </div>
              <div class="form-group">
                <label class="form-label required" for="availableSeats">Available Seats</label>
                <input type="number" class="form-control" id="availableSeats" name="availableSeats" 
                       value="${flight.available_seats}" min="0" required>
              </div>
              <div class="form-group">
                <label class="form-label required" for="pricePerSeat">Price Per Seat ($)</label>
                <input type="number" class="form-control" id="pricePerSeat" name="pricePerSeat" 
                       value="${flight.price_per_seat}" step="0.01" min="0" required>
              </div>
            </div>

            <div class="btn-actions">
              <button type="submit" class="btn btn-primary btn-lg">Update Flight</button>
              <a href="${pageContext.request.contextPath}/admin/flights/view" class="btn btn-secondary btn-lg">Cancel</a>
            </div>
          </form>
        </div>

      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
