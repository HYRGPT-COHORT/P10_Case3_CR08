<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Add Flight" scope="request"/>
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
              <h2 class="card-title">Add New Flight</h2>
              <p class="card-subtitle">Enter the flight details below</p>
            </div>
            
            <%-- Display messages --%>
            <c:if test="${not empty successMessage}">
              <div class="alert alert-success">${successMessage}</div>
            </c:if>
            <c:if test="${not empty errorMessage}">
              <div class="alert alert-error">${errorMessage}</div>
            </c:if>
            
            <form method="post" action="${pageContext.request.contextPath}/admin/flights/add">
              <div class="form-row">
                <div class="form-group">
                  <label class="form-label required" for="flightNumber">Flight Number</label>
                  <input type="text" class="form-control" id="flightNumber" name="flightNumber" 
                         placeholder="e.g., AL101" value="${param.flightNumber}" required>
                  <span class="form-help">Must be unique</span>
                </div>
              </div>
              
              <div class="form-row">
                <div class="form-group">
                  <label class="form-label required" for="source">Source City</label>
                  <input type="text" class="form-control" id="source" name="source" 
                         placeholder="e.g., New York" value="${param.source}" required>
                </div>
                <div class="form-group">
                  <label class="form-label required" for="destination">Destination City</label>
                  <input type="text" class="form-control" id="destination" name="destination" 
                         placeholder="e.g., Los Angeles" value="${param.destination}" required>
                </div>
              </div>
              
              <div class="form-row">
                <div class="form-group">
                  <label class="form-label required" for="departureTime">Departure Time</label>
                  <input type="datetime-local" class="form-control" id="departureTime" name="departureTime" 
                         value="${param.departureTime}" required>
                </div>
                <div class="form-group">
                  <label class="form-label required" for="arrivalTime">Arrival Time</label>
                  <input type="datetime-local" class="form-control" id="arrivalTime" name="arrivalTime" 
                         value="${param.arrivalTime}" required>
                </div>
              </div>
              
              <div class="form-row">
                <div class="form-group">
                  <label class="form-label required" for="capacity">Seat Capacity</label>
                  <input type="number" class="form-control" id="capacity" name="capacity" 
                         value="${param.capacity != null ? param.capacity : '20'}" min="1" required>
                  <span class="form-help">Total number of seats available</span>
                </div>
                <div class="form-group">
                  <label class="form-label required" for="pricePerSeat">Price per Seat ($)</label>
                  <input type="number" class="form-control" id="pricePerSeat" name="pricePerSeat" 
                         step="0.01" min="0" value="${param.pricePerSeat}" placeholder="0.00" required>
                </div>
              </div>
              
              <div class="btn-actions mt-3">
                <button type="submit" class="btn btn-primary btn-lg">Add Flight</button>
                <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-secondary btn-lg">Cancel</a>
              </div>
            </form>
          </div>
        </div>
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>