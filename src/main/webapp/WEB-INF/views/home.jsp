<%@ page pageEncoding="UTF-8" %>
<%@ include file="shared/header.jspf" %>
<section class="hero">
    <div class="hero-copy">
        <h1>Find the right gift</h1>
        <p>Find gift ideas based on age, interests, occasion and budget.</p>
        <c:choose>
            <c:when test="${sessionScope.user.role == 'ADMIN' and adminAvailable}">
                <a class="btn" href="${pageContext.request.contextPath}/admin">Open administration</a>
            </c:when>
            <c:when test="${findAvailable and sessionScope.user.role != 'ADMIN'}">
                <a class="btn" href="${pageContext.request.contextPath}/find">Find my gift</a>
            </c:when>
            <c:when test="${empty sessionScope.user}">
                <a class="btn" href="${pageContext.request.contextPath}/login">Sign in</a>
            </c:when>
        </c:choose>
    </div>
</section>
<section class="home-steps">
    <div class="section-title">
        <h2>How it works</h2>
    </div>
    <div class="steps-grid">
        <article class="panel">
            <h3>Recipient details</h3>
            <p>Enter the recipient’s age and interests.</p>
        </article>
        <article class="panel">
            <h3>Choose the occasion</h3>
            <p>Set the event and your spending limit.</p>
        </article>
        <article class="panel">
            <h3>View gift ideas</h3>
            <p>See ideas with a reason for each, and save your favorites.</p>
        </article>
    </div>
</section>
<%@ include file="shared/footer.jspf" %>
