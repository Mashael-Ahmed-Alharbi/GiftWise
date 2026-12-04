<%@ page pageEncoding="UTF-8" %>
<%@ include file="../shared/header.jspf" %>
<section class="auth-layout">
    <div class="panel auth-card">
        <h2>Sign in</h2>
        <p class="muted">Use your GiftWise account.</p>
        <%@ include file="../shared/error-message.jspf" %>
        <form method="post" action="${pageContext.request.contextPath}/login">
            <input type="hidden" name="csrf" value="${sessionScope.csrf}">
            <label for="email">Email address</label>
            <input id="email" name="email" type="email" maxlength="150" value="${fn:escapeXml(email)}" required autocomplete="email">
            <label for="password">Password</label>
            <input id="password" name="password" type="password" maxlength="128" required autocomplete="current-password">
            <button class="btn full" type="submit">Sign in</button>
        </form>
        <p class="auth-bottom">
            No account?
            <a href="${pageContext.request.contextPath}/register">Create an account</a>
        </p>
    </div>
</section>
<%@ include file="../shared/footer.jspf" %>
