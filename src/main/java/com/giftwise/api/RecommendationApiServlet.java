package com.giftwise.api;
import com.giftwise.service.FindService;
import com.giftwise.model.*;
import com.giftwise.util.Json;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.StringJoiner;
@WebServlet("/api/recommendations")
public class RecommendationApiServlet extends HttpServlet {
    private final FindService service=new FindService();
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
        res.setContentType("application/json;charset=UTF-8");
        try {
            RecommendationResult result=service.search(req,service.occasions(),service.interests());StringJoiner data=new StringJoiner(",","[","]");
            for(Recommendation r:result.getRecommendations()) {Gift g=r.getGift();data.add("{\"gift_id\":"+g.getId()+",\"gift_name\":"+Json.quote(g.getName())+",\"description\":"+Json.quote(g.getDescription())+",\"price\":"+g.getPrice().toPlainString()+",\"reason\":"+Json.quote(r.getReason())+"}");}
            res.getWriter().write("{\"general\":"+result.isGeneral()+",\"recommendations\":"+data+"}");
        }catch(IllegalArgumentException e){res.setStatus(400);res.getWriter().write("{\"error\":"+Json.quote(e.getMessage())+"}");}
        catch(SQLException e){log("API database error",e);res.setStatus(503);res.getWriter().write("{\"error\":\"Catalogue unavailable\"}");}
    }
}
