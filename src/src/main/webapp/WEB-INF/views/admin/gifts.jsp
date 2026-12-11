<%@ page pageEncoding="UTF-8" %>
<%@ include file="../shared/header.jspf" %>
<div class="page-head">
    <div>
        <h1>Gift catalogue</h1>
        <p>Manage the recommendations available to users.</p>
    </div>
    <a class="btn" href="${pageContext.request.contextPath}/admin/gifts/add">+ Add a gift</a>
</div>
<form class="admin-toolbar" method="get" action="${pageContext.request.contextPath}/admin/gifts">
    <input name="q" aria-label="Search gifts" placeholder="Search by gift name" value="${fn:escapeXml(param.q)}">
    <button class="btn outline" type="submit">Search</button>
    <a href="${pageContext.request.contextPath}/admin/gifts">Clear</a>
</form>
<p class="summary">${fn:length(gifts)} gift ideas</p>
<c:choose>
    <c:when test="${empty gifts}">
        <div class="panel empty">
            <h2>No gifts found</h2>
            <p>Try another search or add a gift.</p>
        </div>
    </c:when>
    <c:otherwise>
        <div class="table-wrap">
            <table>
                <thead>
                    <tr>
                        <th>Gift</th>
                        <th>Price (SAR)</th>
                        <th>Age range</th>
                        <th>Interests</th>
                        <th>Occasions</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${gifts}" var="g">
                        <tr data-gift-id="${g.id}">
                            <td>
                                <strong><c:out value="${g.name}"/></strong>
                            </td>
                            <td><c:out value="${g.price}"/></td>
                            <td>${g.minAge}–${g.maxAge}</td>
                            <td><c:out value="${g.interestNames}"/></td>
                            <td><c:out value="${g.occasionNames}"/></td>
                            <td>
                                <div class="table-actions">
                                    <a class="btn outline small" href="${pageContext.request.contextPath}/admin/gifts/edit?id=${g.id}">Edit</a>
                                    <form method="post" action="${pageContext.request.contextPath}/admin/gifts/delete" class="delete-form">
                                        <input type="hidden" name="csrf" value="${sessionScope.csrf}">
                                        <input type="hidden" name="id" value="${g.id}">
                                        <button class="btn danger small" type="submit">Delete</button>
                                    </form>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </c:otherwise>
</c:choose>
<script src="${pageContext.request.contextPath}/assets/js/admin.js" defer>
</script>
<%@ include file="../shared/footer.jspf" %>
