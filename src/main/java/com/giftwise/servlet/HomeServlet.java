package com.giftwise.servlet;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException {req.setAttribute("pageTitle","Home");req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req,res);}
}
