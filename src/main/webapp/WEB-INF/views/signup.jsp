<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <c:set var="pageTitle" value="Sign Up" scope="request"/>
  <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
</head>
<body>
  <div class="page-wrapper">
    <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
    
    <main class="main-content">
      <div class="auth-container">
        <div class="auth-card">
          <div class="auth-header">
            <h2>Create Account</h2>
            <p>Join us to start booking flights</p>
          </div>
          
          <%-- Display error messages --%>
          <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">${errorMessage}</div>
          </c:if>
          
          <%-- ✅ CHANGED: Now uses Spring form tags for validation --%>
          <form:form method="post" 
                     action="${pageContext.request.contextPath}/signup"
                     modelAttribute="signupDTO">
            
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
              <span class="form-help">We'll never share your email with anyone else.</span>
            </div>
            
            <div class="form-group">
              <label class="form-label required" for="password">Password</label>
              <form:password path="password" 
                            class="form-control" 
                            id="password" 
                            placeholder="Create a password" 
                            required="true" 
                            minlength="8"/>
              <form:errors path="password" cssClass="form-error"/>
              <span class="form-help">Must be at least 8 characters long.</span>
            </div>
            
            <div class="form-group">
              <label class="form-label required" for="confirmPassword">Confirm Password</label>
              <form:password path="confirmPassword" 
                            class="form-control" 
                            id="confirmPassword" 
                            placeholder="Confirm your password" 
                            required="true" 
                            minlength="8"/>
              <form:errors path="confirmPassword" cssClass="form-error"/>
            </div>
            
            <div class="form-group">
              <label class="form-label required" for="role">Account Type</label>
              <form:select path="role" class="form-select" id="role" required="true">
                <form:option value="USER">User - Book Flights</form:option>
                <form:option value="ADMIN">Admin - Manage System</form:option>
              </form:select>
              <form:errors path="role" cssClass="form-error"/>
            </div>
            
            <div class="form-group">
              <div class="form-check">
                <input type="checkbox" class="form-check-input" id="terms" name="terms" required>
                <label class="form-check-label" for="terms">
                  I agree to the <a href="#">Terms of Service</a> and <a href="#">Privacy Policy</a>
                </label>
              </div>
            </div>
            
            <div class="form-group">
              <button type="submit" class="btn btn-primary btn-block btn-lg">
                Create Account
              </button>
            </div>
          </form:form>
          
          <div class="auth-footer">
            <p>Already have an account? <a href="${pageContext.request.contextPath}/login">Sign In</a></p>
            <p class="mt-1"><a href="${pageContext.request.contextPath}/home">Back to Home</a></p>
          </div>
        </div>
      </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
  </div>
</body>
</html>
