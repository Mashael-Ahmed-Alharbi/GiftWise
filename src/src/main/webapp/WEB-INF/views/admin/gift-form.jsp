<%@ page pageEncoding="UTF-8" %>
<%@ include file="../shared/header.jspf" %>
<div class="narrow">
    <div class="page-head">
        <div>
            <h1>${edit ? 'Edit gift' : 'Add a gift'}</h1>
            <p>Enter details used by the recommendation logic.</p>
        </div>
    </div>
    <section class="panel">
        <%@ include file="../shared/error-message.jspf" %>
        <form method="post" action="${pageContext.request.contextPath}/admin/gifts/${edit ? 'edit' : 'add'}">
            <input type="hidden" name="csrf" value="${sessionScope.csrf}">
            <c:if test="${edit}">
                <input type="hidden" name="id" value="${giftId}">
            </c:if>
            <div class="form-grid">
                <div class="wide">
                    <label for="name">Gift name</label>
                    <input id="name" name="name" maxlength="120" required value="${fn:escapeXml(name)}">
                </div>
                <div class="wide">
                    <label for="description">Description</label>
                    <textarea id="description" name="description" rows="4" maxlength="1000" required><c:out value="${description}"/></textarea>
                </div>
                <div>
                    <label for="price">Price (SAR)</label>
                    <input id="price" name="price" type="number" min="0" max="100000" step="0.01" required value="${fn:escapeXml(price)}">
                </div>
                <div>
                </div>
                <div>
                    <label for="minAge">Minimum age</label>
                    <input id="minAge" name="minAge" type="number" min="0" max="120" required value="${fn:escapeXml(minAge)}">
                </div>
                <div>
                    <label for="maxAge">Maximum age</label>
                    <input id="maxAge" name="maxAge" type="number" min="0" max="120" required value="${fn:escapeXml(maxAge)}">
                </div>
                <div class="wide">
                    <label>Suitable interests</label>
                    <div class="check-grid">
                        <c:forEach items="${interests}" var="i">
                            <label class="check">
                                <c:choose>
                                    <c:when test="${selectedInterests[i.id]}">
                                        <input name="interest" type="checkbox" value="${i.id}" checked="checked">
                                    </c:when>
                                    <c:otherwise>
                                        <input name="interest" type="checkbox" value="${i.id}">
                                    </c:otherwise>
                                </c:choose>
                                <c:out value="${i.name}"/>
                            </label>
                        </c:forEach>
                    </div>
                </div>
                <div class="wide">
                    <label>Suitable occasions</label>
                    <div class="check-grid">
                        <c:forEach items="${occasions}" var="o">
                            <label class="check">
                                <c:choose>
                                    <c:when test="${selectedOccasions[o.id]}">
                                        <input name="occasion" type="checkbox" value="${o.id}" checked="checked">
                                    </c:when>
                                    <c:otherwise>
                                        <input name="occasion" type="checkbox" value="${o.id}">
                                    </c:otherwise>
                                </c:choose>
                                <c:out value="${o.name}"/>
                            </label>
                        </c:forEach>
                    </div>
                </div>
            </div>
            <div class="actions">
                <button class="btn" type="submit">${edit ? 'Save changes' : 'Add gift'}</button>
                <a class="btn outline" href="${pageContext.request.contextPath}/admin/gifts">Cancel</a>
            </div>
        </form>
    </section>
</div>
<%@ include file="../shared/footer.jspf" %>
