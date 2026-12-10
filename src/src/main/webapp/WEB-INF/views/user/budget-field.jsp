<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<div>
    <label for="budget">Maximum budget (SAR)</label>
    <input id="budget" name="budget" type="number" min="0" max="100000" step="0.01" placeholder="e.g. 150" value="${fn:escapeXml(param.budget)}">
    <p class="field-help">Optional. Leave blank to see ideas at any price.</p>
</div>
