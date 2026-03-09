<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Error" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="container">
        <div class="auth-container">
          <div class="card text-center" style="max-width: 500px; margin: 0 auto;">
            <div style="font-size: 4rem; margin-bottom: 1rem; opacity: 0.5;">&#9888;</div>
            <h2 class="text-danger">Oops! Something went wrong</h2>
            <p class="text-muted">
              <c:out value="${errorMessage}" default="An unexpected error occurred. Please try again later."/>
            </p>
            
            <c:if test="${not empty errorCode}">
              <p class="text-muted" style="font-size: 0.875rem;">Error Code: ${errorCode}</p>
            </c:if>
            
            <div class="btn-actions centered mt-3">
              <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Go to Home</a>
              <button type="button" class="btn btn-secondary" onclick="history.back()">Go Back</button>
            </div>
          </div>
        </div>
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>