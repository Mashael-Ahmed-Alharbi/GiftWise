package com.giftwise.service;
import com.giftwise.dao.GiftDao;
import com.giftwise.model.*;
import com.giftwise.util.FindInput;
import javax.servlet.http.HttpServletRequest;
import java.sql.SQLException;
import java.util.*;
import java.util.function.Predicate;
public class FindService {
    private final GiftDao dao=new GiftDao();
    public List<Option> interests() throws SQLException{return dao.interests();}
    public List<Option> occasions() throws SQLException{return dao.occasions();}
    @SuppressWarnings("unchecked")
    public RecommendationResult search(HttpServletRequest req,List<Option> occasions,List<Option> interests) throws SQLException {
        if(req.getAttribute("constraintError")!=null)throw new IllegalArgumentException(req.getAttribute("constraintError").toString());
        FindInput input=FindInput.parse(req.getParameter("age"),req.getParameter("occasion"),req.getParameterValues("interest"),occasions,interests);
        Object extra=req.getAttribute("giftConstraint");Predicate<Gift> constraint=extra==null?g->true:(Predicate<Gift>)extra;
        return new RecommendationService().recommend(dao.findAll(),input.getAge(),input.getOccasion(),input.getInterests(),constraint);
    }
}
