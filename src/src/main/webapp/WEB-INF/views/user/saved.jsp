<%@ page pageEncoding="UTF-8" %>
<%@ include file="../shared/header.jspf" %>
<div class="page-head">
    <div>
        <h1>Saved gifts</h1>
        <p>View and compare your saved gifts.</p>
    </div>
    <a class="btn" href="${pageContext.request.contextPath}/find">Find more gifts</a>
</div>
<%@ include file="../shared/error-message.jspf" %>
<c:choose>
    <c:when test="${empty savedGifts}">
        <div class="panel empty">
            <h2>No saved gifts yet</h2>
            <p>Save a recommendation to keep it here.</p>
            <a class="btn outline" href="${pageContext.request.contextPath}/find">Explore gift ideas</a>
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
                        <th>Saved on</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${savedGifts}" var="s">
                        <tr>
                            <td>
                                <strong><c:out value="${s.gift.name}"/></strong>
                                <br>
                                <span class="muted"><c:out value="${s.gift.description}"/></span>
                            </td>
                            <td><c:out value="${s.gift.price}"/></td>
                            <td>${s.gift.minAge}–${s.gift.maxAge}</td>
                            <td><c:out value="${s.savedDate}"/></td>
                            <td>
                                <form method="post" action="${pageContext.request.contextPath}/saved">
                                    <input type="hidden" name="csrf" value="${sessionScope.csrf}">
                                    <input type="hidden" name="giftId" value="${s.gift.id}">
                                    <input type="hidden" name="action" value="remove">
                                    <button class="btn danger small" type="submit">Remove</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </c:otherwise>
</c:choose>
<%@ include file="../shared/footer.jspf" %>
