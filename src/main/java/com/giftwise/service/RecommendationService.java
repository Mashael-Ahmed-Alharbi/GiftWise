package com.giftwise.service;
import com.giftwise.model.*;
import java.util.*;
import java.util.function.Predicate;
public class RecommendationService {
    public RecommendationResult recommend(List<Gift> catalogue,int age,int occasion,Set<Integer> interests,Predicate<Gift> constraint){
        List<Recommendation> matched=new ArrayList<>(), general=new ArrayList<>();
        for(Gift gift:catalogue){
            if(age<gift.getMinAge()||age>gift.getMaxAge()||!gift.getOccasions().containsKey(occasion)||!constraint.test(gift))continue;
            List<String> common=new ArrayList<>();for(int id:interests)if(gift.getInterests().containsKey(id))common.add(gift.getInterests().get(id));
            String event=gift.getOccasions().get(occasion);
            if(!common.isEmpty())matched.add(new Recommendation(gift,"Matches "+String.join(", ",common)+" and suits "+event+" for this age.",common.size()));
            else general.add(new Recommendation(gift,"General idea suitable for "+event+" and the recipient's age.",0));
        }
        boolean fallback=matched.isEmpty()&&!general.isEmpty();List<Recommendation> result=fallback?general:matched;
        result.sort(Comparator.comparingInt(Recommendation::getScore).reversed().thenComparing(r->r.getGift().getPrice()).thenComparingInt(r->r.getGift().getId()));
        return new RecommendationResult(new ArrayList<>(result.subList(0,Math.min(5,result.size()))),fallback);
    }
}
