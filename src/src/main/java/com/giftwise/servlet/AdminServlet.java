package com.giftwise.servlet;
import com.giftwise.dao.*;
import com.giftwise.model.*;
import com.giftwise.util.GiftInput;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;
@WebServlet(urlPatterns={"/admin","/admin/gifts","/admin/gifts/add","/admin/gifts/edit","/admin/gifts/delete"})
public class AdminServlet extends HttpServlet {
    private final GiftDao catalogue=new GiftDao();private final AdminGiftDao dao=new AdminGiftDao();
    private void view(HttpServletRequest req,HttpServletResponse res,String name,String title) throws ServletException,IOException{req.setAttribute("pageTitle",title);req.getRequestDispatcher("/WEB-INF/views/admin/"+name+".jsp").forward(req,res);}
    private int id(HttpServletRequest req){try{int id=Integer.parseInt(req.getParameter("id"));if(id>0)return id;}catch(NumberFormatException ignored){}throw new IllegalArgumentException("Invalid gift ID.");}
    private void options(HttpServletRequest req) throws SQLException{req.setAttribute("interests",catalogue.interests());req.setAttribute("occasions",catalogue.occasions());}
    private Map<Integer,Boolean> selected(String[] input){Map<Integer,Boolean> map=new HashMap<>();if(input!=null)for(String v:input){try{map.put(Integer.parseInt(v),true);}catch(NumberFormatException ignored){}}return map;}
    private void form(HttpServletRequest req,HttpServletResponse res,boolean edit,boolean submitted) throws SQLException,ServletException,IOException{
        req.setAttribute("edit",edit);options(req);Gift gift=null;
        if(edit){int id=id(req);gift=catalogue.find(id);if(gift==null){res.sendError(404);return;}req.setAttribute("giftId",id);}
        if(submitted){for(String k:List.of("name","description","price","minAge","maxAge"))req.setAttribute(k,req.getParameter(k));req.setAttribute("selectedInterests",selected(req.getParameterValues("interest")));req.setAttribute("selectedOccasions",selected(req.getParameterValues("occasion")));}
        else if(gift!=null){req.setAttribute("name",gift.getName());req.setAttribute("description",gift.getDescription());req.setAttribute("price",gift.getPrice());req.setAttribute("minAge",gift.getMinAge());req.setAttribute("maxAge",gift.getMaxAge());Map<Integer,Boolean> i=new HashMap<>(),o=new HashMap<>();gift.getInterests().keySet().forEach(k->i.put(k,true));gift.getOccasions().keySet().forEach(k->o.put(k,true));req.setAttribute("selectedInterests",i);req.setAttribute("selectedOccasions",o);}
        view(req,res,"gift-form",edit?"Edit gift":"Add gift");
    }
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
        try{switch(req.getServletPath()){
            case "/admin"->{req.setAttribute("counts",dao.counts());view(req,res,"dashboard","Administration");}
            case "/admin/gifts"->{String q=req.getParameter("q");String search=q==null?"":q.trim().toLowerCase(Locale.ROOT);req.setAttribute("gifts",catalogue.findAll().stream().filter(g->g.getName().toLowerCase(Locale.ROOT).contains(search)).toList());view(req,res,"gifts","Gift catalogue");}
            case "/admin/gifts/add"->form(req,res,false,false);
            case "/admin/gifts/edit"->form(req,res,true,false);
            default->res.sendError(405);
        }}catch(IllegalArgumentException e){res.sendError(400);}catch(SQLException e){log("Admin catalogue failed",e);res.sendError(503);}
    }
    @Override protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException{
        String path=req.getServletPath();boolean edit=path.equals("/admin/gifts/edit");
        try{
            if(path.equals("/admin/gifts/delete")){if(!dao.delete(id(req))){res.sendError(404);return;}req.getSession().setAttribute("notice","Gift deleted.");}
            else if(edit||path.equals("/admin/gifts/add")){
                GiftInput data;
                try{data=GiftInput.parse(req.getParameter("name"),req.getParameter("description"),req.getParameter("price"),req.getParameter("minAge"),req.getParameter("maxAge"),req.getParameterValues("interest"),req.getParameterValues("occasion"),catalogue.interests(),catalogue.occasions());}
                catch(IllegalArgumentException e){req.setAttribute("error",e.getMessage());res.setStatus(400);form(req,res,edit,true);return;}
                if(edit){if(!dao.update(id(req),data)){res.sendError(404);return;}}else dao.create(data);
                req.getSession().setAttribute("notice",edit?"Gift updated.":"Gift added.");
            }else{res.sendError(405);return;}
            res.sendRedirect(req.getContextPath()+"/admin/gifts");
        }catch(IllegalArgumentException e){res.sendError(400);}catch(SQLException e){log("Admin gift change failed",e);res.sendError(503);}
    }
}
