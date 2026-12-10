<%@ page pageEncoding="UTF-8" %>
<%@ include file="../shared/header.jspf" %>
<div class="page-head">
    <div>
        <h1>Find a gift</h1>
        <p>Tell us a little about the person you are buying for.</p>
    </div>
</div>
<section class="panel form-panel">
    <%@ include file="../shared/error-message.jspf" %>
    <form id="find-form" method="get" action="${pageContext.request.contextPath}/find">
        <input type="hidden" name="search" value="1">
        <div class="form-grid">
            <div>
                <label for="age">Recipient age</label>
                <input id="age" name="age" type="number" min="0" max="120" required value="${fn:escapeXml(param.age)}" placeholder="e.g. 23">
            </div>
            <div>
                <label for="occasion">Occasion</label>
                <select id="occasion" name="occasion" required>
                    <option value="">Choose an occasion</option>
                    <c:forEach items="${occasions}" var="o">
                        <c:choose>
                            <c:when test="${selectedOccasion == o.id}">
                                <option value="${o.id}" selected="selected"><c:out value="${o.name}"/></option>
                            </c:when>
                            <c:otherwise>
                                <option value="${o.id}"><c:out value="${o.name}"/></option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </div>
            <div class="wide">
                <label>Recipient interests</label>
                <p class="field-help">Choose one or more interests.</p>
                <div class="check-grid">
                    <c:forEach items="${interests}" var="i">
                        <label class="check">
                            <c:choose>
                                <c:when test="${chosen[i.id]}">
                                    <input type="checkbox" name="interest" value="${i.id}" checked="checked">
                                </c:when>
                                <c:otherwise>
                                    <input type="checkbox" name="interest" value="${i.id}">
                                </c:otherwise>
                            </c:choose>
                            <c:out value="${i.name}"/>
                        </label>
                    </c:forEach>
                </div>
            </div>
            <c:if test="${budgetEnabled}">
                <jsp:include page="budget-field.jsp"/>
            </c:if>
        </div>
        <div class="actions">
            <button class="btn" type="submit">Show gift ideas</button>
            <a class="btn outline" href="${pageContext.request.contextPath}/find">Reset</a>
        </div>
    </form>
</section>
<c:if test="${not empty result}">
    <section class="home-steps" id="results">
        <div class="page-head">
            <div>
                <h2>Gift recommendations</h2>
            </div>
        </div>
        <c:if test="${result.general}">
            <div class="alert info" id="general-message">No interest-specific match was found. These are general ideas for the selected age and occasion.</div>
        </c:if>
        <c:choose>
            <c:when test="${empty result.recommendations}">
                <div class="panel empty" id="no-results">
                    <h2>No gifts found</h2>
                    <p>Try a different interest, occasion or budget. We do not show gifts above your budget.</p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="gift-grid">
                    <c:forEach items="${result.recommendations}" var="r">
                        <article class="panel gift-card" data-gift-id="${r.gift.id}">
                            <div class="gift-body">
                                <span class="tag"><c:out value="${r.gift.interestNames}"/></span>
                                <h3><c:out value="${r.gift.name}"/></h3>
                                <p class="price"><c:out value="${r.gift.price}"/> SAR</p>
                                <p><c:out value="${r.gift.description}"/></p>
                                <p class="reason">
                                    <strong>Why this gift?</strong>
                                    <br>
                                    <c:out value="${r.reason}"/>
                                </p>
                                <c:if test="${savedEnabled}">
                                    <form method="post" action="${pageContext.request.contextPath}/saved">
                                        <input type="hidden" name="csrf" value="${sessionScope.csrf}">
                                        <input type="hidden" name="action" value="save">
                                        <input type="hidden" name="giftId" value="${r.gift.id}">
                                        <button class="btn outline full" type="submit">Save gift</button>
                                    </form>
                                </c:if>
                            </div>
                        </article>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </section>
</c:if>
<%@ include file="../shared/footer.jspf" %>
