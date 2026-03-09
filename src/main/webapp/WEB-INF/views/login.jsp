<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Login" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="auth-container">
        <div class="auth-card">
          <div class="auth-header">
            <h2>Welcome Back</h2>
            <p>Sign in to continue booking flights</p>
          </div>
          
          <%-- Display messages --%>
          <c:if test="${not empty successMessage}">
            <div class="alert alert-success">${successMessage}</div>
          </c:if>
          
          <c:if test="${not empty errorMessage}">
		    <div class="alert alert-danger">
		        ${errorMessage}
		    </div>
		    <%-- Clear the error message after displaying it --%>
		    <% session.removeAttribute("errorMessage"); %>
		  </c:if>

          
          <%-- ✅ UPDATED: Spring form with LoginDTO --%>
          <form:form method="post" 
                     action="${pageContext.request.contextPath}/login"
                     modelAttribute="loginDTO">
            
            <div class="form-group">
              <label class="form-label required" for="email">Email Address</label>
              <form:input path="email" 
                         type="email" 
                         class="form-control" 
                         id="email" 
                         placeholder="Enter your email" 
                         required="true" 
                         autofocus="true"/>
              <form:errors path="email" cssClass="form-error"/>
            </div>
            
            <div class="form-group">
              <label class="form-label required" for="password">Password</label>
              <form:password path="password" 
                            class="form-control" 
                            id="password" 
                            placeholder="Enter your password" 
                            required="true"/>
              <form:errors path="password" cssClass="form-error"/>
            </div>
            
            <div class="form-group">
              <button type="submit" class="btn btn-primary btn-block btn-lg">
                Sign In
              </button>
            </div>
          </form:form>
          
          <div class="auth-footer">
            <p>Don't have an account? <a href="${pageContext.request.contextPath}/signup">Sign Up</a></p>
            <p class="mt-1"><a href="${pageContext.request.contextPath}/flight/home">Back to Home</a></p>
          </div>
        </div>
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
