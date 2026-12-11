<%@ page pageEncoding="UTF-8" %>
<%@ page isErrorPage="true" %>
<%@ include file="shared/header.jspf" %>
<section class="panel empty">
    <h1>Something went wrong</h1>
    <c:choose>
        <c:when test="${requestScope['javax.servlet.error.status_code'] == 403}">
            <p>You do not have permission to perform this action, or the form has expired.</p>
        </c:when>
        <c:when test="${requestScope['javax.servlet.error.status_code'] == 404}">
            <p>The requested page or gift could not be found.</p>
        </c:when>
        <c:when test="${requestScope['javax.servlet.error.status_code'] == 400}">
            <p>The request contains invalid information.</p>
        </c:when>
        <c:otherwise>
            <p>The request could not be completed. Please try again.</p>
        </c:otherwise>
    </c:choose>
    <a class="btn" href="${pageContext.request.contextPath}/home">Return home</a>
</section>
<%@ include file="shared/footer.jspf" %>
