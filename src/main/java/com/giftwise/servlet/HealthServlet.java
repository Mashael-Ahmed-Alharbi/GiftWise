package com.giftwise.servlet;
import com.giftwise.config.Db;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
@WebServlet("/health")
public class HealthServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse resp) throws IOException {
        resp.setContentType("text/plain;charset=UTF-8");
        try(Connection c=Db.open(); Statement s=c.createStatement(); ResultSet r=s.executeQuery("SELECT COUNT(*) FROM gifts")) {
            r.next(); resp.getWriter().println("GiftWise database: OK. Gifts: "+r.getInt(1));
        } catch(SQLException | LinkageError e) {
            log("Database health check failed",e); resp.setStatus(503); resp.getWriter().println("Database unavailable. Check local configuration.");
        }
    }
}
