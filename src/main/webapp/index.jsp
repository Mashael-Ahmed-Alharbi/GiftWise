<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String path = "/health";
    if (application.getServletRegistration("com.giftwise.servlet.HomeServlet") != null) {
        path = "/home";
    }
    response.sendRedirect(request.getContextPath() + path);
%>
