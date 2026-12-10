package com.giftwise.servlet;
import com.giftwise.dao.SavedGiftDao;
import com.giftwise.model.User;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
@WebServlet("/saved")
public class SavedServlet extends HttpServlet {
    private final SavedGiftDao dao=new SavedGiftDao();
    private User user(HttpServletRequest req){return (User)req.getSession().getAttribute("user");}
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        req.setAttribute("pageTitle","Saved gifts");try{req.setAttribute("savedGifts",dao.list(user(req).getId()));}catch(SQLException e){log("Saved gifts unavailable",e);res.setStatus(503);req.setAttribute("error","Saved gifts are temporarily unavailable.");}req.getRequestDispatcher("/WEB-INF/views/user/saved.jsp").forward(req,res);
    }
    @Override protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException {
        int id;try{id=Integer.parseInt(req.getParameter("giftId"));if(id<=0)throw new NumberFormatException();}catch(NumberFormatException e){res.sendError(400);return;}
        String action=req.getParameter("action");if(!"save".equals(action)&&!"remove".equals(action)){res.sendError(400);return;}
        String notice;
        try{if("save".equals(action))notice=dao.save(user(req).getId(),id)?"Gift saved to your list.":"This gift is already saved.";else notice=dao.remove(user(req).getId(),id)?"Gift removed.":"Gift was not in your list.";}
        catch(SQLIntegrityConstraintViolationException e){res.sendError(404);return;}
        catch(SQLException e){log("Saved gift update failed",e);res.sendError(503);return;}
        req.getSession().setAttribute("notice",notice);
        String query=(String)req.getSession().getAttribute("lastFindQuery");
        String target="save".equals(action)&&query!=null&&query.length()<1800&&!query.contains("\r")&&!query.contains("\n")?"/find?"+query:"/saved";
        res.sendRedirect(req.getContextPath()+target);
    }
}
