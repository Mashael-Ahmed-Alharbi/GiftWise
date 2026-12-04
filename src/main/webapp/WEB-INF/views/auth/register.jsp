<%@ page pageEncoding="UTF-8" %>
<%@ include file="../shared/header.jspf" %>
<section class="auth-layout">
    <div class="panel auth-card">
        <h2>Create account</h2>
        <p class="muted">Enter your account details.</p>
        <%@ include file="../shared/error-message.jspf" %>
        <form method="post" action="${pageContext.request.contextPath}/register">
            <input type="hidden" name="csrf" value="${sessionScope.csrf}">
            <label for="fullName">Full name</label>
            <input id="fullName" name="fullName" maxlength="100" value="${fn:escapeXml(fullName)}" required autocomplete="name">
            <label for="email">Email address</label>
            <input id="email" name="email" type="email" maxlength="150" value="${fn:escapeXml(email)}" required autocomplete="email">
            <label for="password">Password</label>
            <input id="password" name="password" type="password" maxlength="128" required autocomplete="new-password">
            <p class="field-help">Password must contain at least 8 characters.</p>
            <label for="confirmPassword">Confirm password</label>
            <input id="confirmPassword" name="confirmPassword" type="password" maxlength="128" required autocomplete="new-password">
            <button class="btn full" type="submit">Create account</button>
        </form>
        <p class="auth-bottom">
            Already registered?
            <a href="${pageContext.request.contextPath}/login">Sign in</a>
        </p>
    </div>
</section>
<%@ include file="../shared/footer.jspf" %>
