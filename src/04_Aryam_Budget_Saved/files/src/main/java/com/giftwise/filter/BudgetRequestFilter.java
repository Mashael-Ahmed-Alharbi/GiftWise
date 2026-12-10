package com.giftwise.filter;
import com.giftwise.service.BudgetFilter;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
@WebFilter(urlPatterns={"/find","/api/recommendations"})
public class BudgetRequestFilter implements Filter {
    @Override public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain) throws IOException,ServletException {
        HttpServletRequest req=(HttpServletRequest)request;
        try{req.setAttribute("giftConstraint",BudgetFilter.within(BudgetFilter.parse(req.getParameter("budget"))));}
        catch(IllegalArgumentException e){req.setAttribute("constraintError",e.getMessage());}
        chain.doFilter(request,response);
    }
}
