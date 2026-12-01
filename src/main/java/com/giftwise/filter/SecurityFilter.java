package com.giftwise.filter;
import com.giftwise.model.User;
import com.giftwise.util.AccessRules;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Base64;
@WebFilter("/*")
public class SecurityFilter implements Filter {
    @Override public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain) throws IOException,ServletException {
        HttpServletRequest req=(HttpServletRequest)request; HttpServletResponse res=(HttpServletResponse)response;
        req.setCharacterEncoding("UTF-8"); res.setCharacterEncoding("UTF-8");
        res.setHeader("X-Content-Type-Options","nosniff");res.setHeader("X-Frame-Options","DENY");
        res.setHeader("Referrer-Policy","no-referrer");
        res.setHeader("Content-Security-Policy","default-src 'self'; style-src 'self'; img-src 'self' data:; script-src 'self'; base-uri 'self'; frame-ancestors 'none'; form-action 'self'");
        String path=req.getServletPath();
        if(path.startsWith("/assets/")){chain.doFilter(request,response);return;}
        res.setHeader("Cache-Control","no-store");
        req.setAttribute("findAvailable",req.getServletContext().getServletRegistration("com.giftwise.servlet.FindServlet")!=null);
        req.setAttribute("savedAvailable",req.getServletContext().getServletRegistration("com.giftwise.servlet.SavedServlet")!=null);
        req.setAttribute("adminAvailable",req.getServletContext().getServletRegistration("com.giftwise.servlet.AdminServlet")!=null);
        HttpSession session=req.getSession();session.setMaxInactiveInterval(1800);
        if(session.getAttribute("csrf")==null){byte[] bytes=new byte[32];new SecureRandom().nextBytes(bytes);session.setAttribute("csrf",Base64.getUrlEncoder().withoutPadding().encodeToString(bytes));}
        User user=(User)session.getAttribute("user");
        if(!AccessRules.allowed(path,user==null?null:user.getRole())) {
            if(path.startsWith("/api/")){res.setStatus(user==null?401:403);res.setContentType("application/json");res.getWriter().write("{\"error\":\"Access denied\"}");}
            else if(user==null)res.sendRedirect(req.getContextPath()+"/login");else res.sendError(403);
            return;
        }
        if("POST".equalsIgnoreCase(req.getMethod())&&!session.getAttribute("csrf").equals(req.getParameter("csrf"))){res.sendError(403);return;}
        Object notice=session.getAttribute("notice");if(notice!=null&&!path.startsWith("/api/")){req.setAttribute("notice",notice);session.removeAttribute("notice");}
        chain.doFilter(request,response);
    }
}
