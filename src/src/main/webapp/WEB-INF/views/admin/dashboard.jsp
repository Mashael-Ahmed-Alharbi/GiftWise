<%@ page pageEncoding="UTF-8" %>
<%@ include file="../shared/header.jspf" %>
<div class="page-head">
    <div>
        <h1>Admin dashboard</h1>
        <p>View catalogue statistics.</p>
    </div>
    <a class="btn" href="${pageContext.request.contextPath}/admin/gifts/add">+ Add a gift</a>
</div>
<div class="stat-grid">
    <article class="panel stat">
        <p>Gift ideas</p>
        <strong>${counts.gifts}</strong>
    </article>
    <article class="panel stat">
        <p>Interests</p>
        <strong>${counts.interests}</strong>
    </article>
    <article class="panel stat">
        <p>Occasions</p>
        <strong>${counts.occasions}</strong>
    </article>
    <article class="panel stat">
        <p>Registered users</p>
        <strong>${counts.users}</strong>
    </article>
    <article class="panel stat">
        <p>Saved gifts</p>
        <strong>${counts.saved}</strong>
    </article>
</div>
<section class="panel home-steps">
    <h2>Gift catalogue</h2>
    <p>Review gift descriptions, age ranges, prices, interests and occasions.</p>
    <a class="btn outline" href="${pageContext.request.contextPath}/admin/gifts">Manage gifts</a>
</section>
<%@ include file="../shared/footer.jspf" %>
