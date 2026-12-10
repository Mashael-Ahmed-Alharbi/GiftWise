package com.giftwise.servlet;
import com.giftwise.service.FindService;
import com.giftwise.model.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;
@WebServlet("/find")
public class FindServlet extends HttpServlet {
    private final FindService service=new FindService();
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        req.setAttribute("pageTitle","Find a gift");
        req.setAttribute("budgetEnabled",getServletContext().getFilterRegistration("com.giftwise.filter.BudgetRequestFilter")!=null);
        req.setAttribute("savedEnabled",getServletContext().getServletRegistration("com.giftwise.servlet.SavedServlet")!=null);
        Map<Integer,Boolean> chosen=new HashMap<>();String[] ids=req.getParameterValues("interest");if(ids!=null)for(String id:ids){try{chosen.put(Integer.parseInt(id),true);}catch(NumberFormatException ignored){}}
        req.setAttribute("chosen",chosen);
        try { req.setAttribute("selectedOccasion",Integer.parseInt(req.getParameter("occasion"))); }
        catch(NumberFormatException ignored) {}
        try {
            List<Option> interests=service.interests(),occasions=service.occasions();req.setAttribute("interests",interests);req.setAttribute("occasions",occasions);
            if(req.getParameter("search")!=null){
                RecommendationResult result=service.search(req,occasions,interests);req.setAttribute("result",result);req.getSession().setAttribute("lastFindQuery",req.getQueryString());
            }
        }catch(IllegalArgumentException e){res.setStatus(400);req.setAttribute("error",e.getMessage());}
        catch(SQLException e){log("Gift recommendation failed",e);res.setStatus(503);req.setAttribute("error","Gift catalogue is temporarily unavailable.");}
        req.getRequestDispatcher("/WEB-INF/views/user/find.jsp").forward(req,res);
    }
}
