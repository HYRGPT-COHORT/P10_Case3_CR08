<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%-- 
  Common Footer Include
  Include this at the bottom of each JSP page body
  Usage: <jsp:include page="/WEB-INF/views/includes/footer.jsp"/>
--%>
<footer class="footer">
	<div class="container">
		<p class="footer-text">&copy; 2026 FlyHigh Flight Reservation
			System. All rights reserved.</p>
		<div class="footer-links">
			<a href="${pageContext.request.contextPath}/home">Home</a> <a
				href="${pageContext.request.contextPath}/info/about">About Us</a> <a
				href="${pageContext.request.contextPath}/info/contact">Contact</a> <a
				href="${pageContext.request.contextPath}/info/privacy">Privacy
				Policy</a> <a href="${pageContext.request.contextPath}/info/terms">Terms
				of Service</a>

		</div>
	</div>
</footer>
