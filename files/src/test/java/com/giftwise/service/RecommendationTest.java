package com.giftwise.service;
import com.giftwise.model.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class RecommendationTest {
    private Gift gift(int id,int min,int max,int interest,int occasion){Gift g=new Gift(id,"Gift "+id,"Description",new BigDecimal("50.00"),min,max);g.getInterests().put(interest,"Photography");g.getOccasions().put(occasion,"Graduation");return g;}
    @Test void ageOccasionAndInterest(){Gift a=gift(1,10,30,1,2),b=gift(2,40,80,1,2),c=gift(3,10,30,1,3),d=gift(4,10,30,2,2);RecommendationResult r=new RecommendationService().recommend(List.of(a,b,c,d),23,2,Set.of(1),g->true);assertEquals(1,r.getRecommendations().size());assertEquals(1,r.getRecommendations().get(0).getGift().getId());assertFalse(r.isGeneral());}
    @Test void fallbackAndEmpty(){Gift a=gift(1,10,30,1,2);RecommendationService s=new RecommendationService();assertTrue(s.recommend(List.of(a),23,2,Set.of(3),g->true).isGeneral());assertTrue(s.recommend(List.of(a),99,2,Set.of(3),g->true).getRecommendations().isEmpty());}
    @Test void ranksAndLimits(){List<Gift> gifts=new ArrayList<>();for(int i=1;i<=7;i++)gifts.add(gift(i,0,100,1,2));gifts.get(6).getInterests().put(2,"Travel");var r=new RecommendationService().recommend(gifts,23,2,Set.of(1,2),g->true);assertEquals(5,r.getRecommendations().size());assertEquals(7,r.getRecommendations().get(0).getGift().getId());}
}
