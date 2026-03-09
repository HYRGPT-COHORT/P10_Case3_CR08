<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Add Passenger" scope="request"/>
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
              <h2 class="card-title">Add Passenger Details</h2>
              <p class="card-subtitle">
                Passenger <strong><c:out value="${param.step}" default="1"/></strong> 
                of <strong><c:out value="${param.total}" default="${param.passengers}"/></strong>
                &nbsp;|&nbsp; Flight: <strong><c:out value="${param.flightNumber}"/></strong>
              </p>
            </div>
            
            <%-- Progress Indicator --%>
            <c:set var="currentStep" value="${param.step != null ? param.step : 1}"/>
            <c:set var="totalSteps" value="${param.total != null ? param.total : param.passengers}"/>
            <div class="progress-bar mb-3" style="height: 4px; background: var(--color-gray-200); border-radius: 2px;">
              <div style="width: ${(currentStep / totalSteps) * 100}%; height: 100%; background: var(--color-primary); border-radius: 2px; transition: width 0.3s ease;"></div>
            </div>
            
            <%-- Display messages --%>
            <c:if test="${not empty errorMessage}">
              <div class="alert alert-error">${errorMessage}</div>
            </c:if>
            
            <form method="post" action="${pageContext.request.contextPath}/booking/add-passenger">
              <div class="form-row">
                <div class="form-group">
                  <label class="form-label required" for="passengerName">Passenger Name</label>
                  <input type="text" class="form-control" id="passengerName" name="passengerName" 
                         placeholder="Enter full name as per ID" required>
                </div>
              </div>
              
              <div class="form-row">
                <div class="form-group">
                  <label class="form-label required" for="age">Age</label>
                  <input type="number" class="form-control" id="age" name="age" 
                         min="0" max="120" placeholder="Age" required>
                </div>
                <div class="form-group">
                  <label class="form-label required" for="gender">Gender</label>
                  <select class="form-select" id="gender" name="gender" required>
                    <option value="">Select Gender</option>
                    <option value="Male">Male</option>
                    <option value="Female">Female</option>
                    <option value="Other">Other</option>
                  </select>
                </div>
              </div>
              
              <%-- Hidden fields to maintain booking flow --%>
              <input type="hidden" name="flightId" value="${param.flightId}"/>
              <input type="hidden" name="flightNumber" value="${param.flightNumber}"/>
              <input type="hidden" name="journeyDate" value="${param.journeyDate}"/>
              <input type="hidden" name="passengers" value="${param.passengers}"/>
              <input type="hidden" name="step" value="${currentStep}"/>
              <input type="hidden" name="total" value="${totalSteps}"/>
              
              <div class="btn-actions mt-3">
                <c:choose>
                  <c:when test="${currentStep < totalSteps}">
                    <button type="submit" class="btn btn-primary btn-lg">Add & Continue to Next Passenger</button>
                  </c:when>
                  <c:otherwise>
                    <button type="submit" class="btn btn-success btn-lg">Add & Complete Booking</button>
                  </c:otherwise>
                </c:choose>
                <a href="${pageContext.request.contextPath}/booking/form?flightId=${param.flightId}" 
                   class="btn btn-secondary btn-lg">Back</a>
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