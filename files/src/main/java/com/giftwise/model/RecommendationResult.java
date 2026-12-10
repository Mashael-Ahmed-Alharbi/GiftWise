package com.giftwise.model;
import java.util.List;
public class RecommendationResult {
    private final List<Recommendation> recommendations;
    private final boolean general;
    public RecommendationResult(List<Recommendation> recommendations,boolean general){this.recommendations=recommendations;this.general=general;}
    public List<Recommendation> getRecommendations(){return recommendations;}
    public boolean isGeneral(){return general;}
}
