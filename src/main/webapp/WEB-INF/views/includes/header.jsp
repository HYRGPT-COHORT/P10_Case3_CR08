<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 
  Common Header Include
  Include this at the top of each JSP page body
  Usage: <jsp:include page="/WEB-INF/views/includes/header.jsp"/>
--%>
<header class="header">
  <div class="container">
    <a href="${pageContext.request.contextPath}/flight/home" class="logo">
      <span class="logo-icon">&#9992;</span>
      <span>FlyHigh</span>
    </a>
    
    <nav class="nav">
      <a href="${pageContext.request.contextPath}/flight/home" class="nav-link">Home</a>
      
      <c:choose>
        <%-- Show different navigation based on login status --%>
        <c:when test="${not empty sessionScope.loggedInUser}">
          <%-- Check if admin or regular user --%>
          <c:choose>
            <c:when test="${sessionScope.loggedInUser.role == 'ADMIN'}">
              <a href="${pageContext.request.contextPath}/admin/dashboard" class="nav-link">Dashboard</a>
              <a href="${pageContext.request.contextPath}/admin/flights/view" class="nav-link">Manage Flights</a>
              <a href="${pageContext.request.contextPath}/admin/flights/add" class="nav-link">Add Flight</a>
            </c:when>
            <c:otherwise>
              <a href="${pageContext.request.contextPath}/user/dashboard" class="nav-link">My Dashboard</a>
              <a href="${pageContext.request.contextPath}/user/bookings" class="nav-link">My Bookings</a>
            </c:otherwise>
          </c:choose>
          
          <div class="nav-user">
            <span class="nav-link text-muted">${sessionScope.loggedInUser.email}</span>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline-secondary btn-sm">Logout</a>
          </div>
        </c:when>
        
        <c:otherwise>
          <a href="${pageContext.request.contextPath}/login" class="nav-link">Login</a>
          <a href="${pageContext.request.contextPath}/signup" class="btn btn-primary btn-sm">Sign Up</a>
        </c:otherwise>
      </c:choose>
    </nav>
  </div>
  
</header>
