<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%-- 
  Common Head Include
  Include this in the <head> section of each JSP page
  Usage: <jsp:include page="/WEB-INF/views/includes/head.jsp"/>
  
  Pass page-specific title using:
  <c:set var="pageTitle" value="Page Title" scope="request"/>
--%>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<meta name="description" content="SkyReserve - Book your flights with ease">
<title><c:out value="${pageTitle}" default="SkyReserve"/> - Flight Reservation System</title>

<%-- Base Styles --%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/forms.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/buttons.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/tables.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/dashboard.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/tickets.css">

<%-- Favicon --%>
<link rel="icon" type="image/svg+xml" href="data:image/svg+xml,<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 100 100'><text y='.9em' font-size='90'>&#9992;</text></svg>">
