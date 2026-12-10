package com.giftwise.dao;
import com.giftwise.service.RecommendationService;
import org.junit.jupiter.api.*;
import java.util.Set;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
class CatalogueTest {
    @Test void proposalScenario() throws Exception {Assumptions.assumeTrue(Boolean.getBoolean("giftwise.integration"));GiftDao dao=new GiftDao();var r=new RecommendationService().recommend(dao.findAll(),23,2,Set.of(1,2),g->g.getPrice().compareTo(new BigDecimal("150"))<=0);assertEquals(5,r.getRecommendations().size());assertFalse(r.isGeneral());assertTrue(r.getRecommendations().stream().allMatch(x->x.getGift().getPrice().compareTo(new BigDecimal("150"))<=0));}
}
