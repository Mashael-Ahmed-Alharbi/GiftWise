package com.giftwise.model;
public class Recommendation {
    private final Gift gift;
    private final String reason;
    private final int score;
    public Recommendation(Gift gift,String reason,int score){this.gift=gift;this.reason=reason;this.score=score;}
    public Gift getGift(){return gift;}
    public String getReason(){return reason;}
    public int getScore(){return score;}
}
