package com.giftwise.servlet;
import com.giftwise.dao.UserDao;
import com.giftwise.model.User;
import com.giftwise.util.AuthValidation;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
@WebServlet(urlPatterns={"/login","/register","/logout"})
public class AuthServlet extends HttpServlet {
    private final UserDao dao=new UserDao();
    private void view(HttpServletRequest req,HttpServletResponse res,String name) throws ServletException,IOException {
        req.setAttribute("pageTitle",name.equals("login")?"Sign in":"Create account");req.getRequestDispatcher("/WEB-INF/views/auth/"+name+".jsp").forward(req,res);
    }
    private void destination(HttpServletRequest req,HttpServletResponse res,User user) throws IOException {
        String target="ADMIN".equals(user.getRole())&&getServletContext().getServletRegistration("com.giftwise.servlet.AdminServlet")!=null?"/admin":"/home";res.sendRedirect(req.getContextPath()+target);
    }
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        if(req.getServletPath().equals("/logout")){res.sendError(405);return;}
        User user=(User)req.getSession().getAttribute("user");if(user!=null){destination(req,res,user);return;}
        view(req,res,req.getServletPath().equals("/register")?"register":"login");
    }
    @Override protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {
        if(req.getServletPath().equals("/logout")){req.getSession().invalidate();res.sendRedirect(req.getContextPath()+"/home");return;}
        User existing=(User)req.getSession().getAttribute("user");if(existing!=null){destination(req,res,existing);return;}
        String email=AuthValidation.email(req.getParameter("email")),password=req.getParameter("password");req.setAttribute("email",email);
        boolean register=req.getServletPath().equals("/register");
        try {
            if(register){
                String name=req.getParameter("fullName");req.setAttribute("fullName",name);
                String error=AuthValidation.registrationError(name,email,password);
                if(error==null&&!password.equals(req.getParameter("confirmPassword")))error="Passwords do not match.";
                if(error==null&&!dao.create(name.trim(),email,password))error="An account with this email already exists.";
                if(error!=null){req.setAttribute("error",error);res.setStatus(400);view(req,res,"register");return;}
                req.getSession().setAttribute("notice","Account created. Please sign in.");res.sendRedirect(req.getContextPath()+"/login");return;
            }
            User user=AuthValidation.validEmail(email)&&password!=null&&password.length()<=128?dao.authenticate(email,password):null;
            if(user==null){req.setAttribute("error","Email or password is incorrect.");res.setStatus(401);view(req,res,"login");return;}
            req.getSession().invalidate();req.getSession(true).setAttribute("user",user);destination(req,res,user);
        }catch(SQLException e){log("Authentication database error",e);res.setStatus(503);req.setAttribute("error","The service is temporarily unavailable.");view(req,res,register?"register":"login");}
    }
}
