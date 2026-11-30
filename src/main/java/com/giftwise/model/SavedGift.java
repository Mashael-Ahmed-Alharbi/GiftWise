package com.giftwise.model;
public class SavedGift {
    private final Gift gift;
    private final String savedDate;
    public SavedGift(Gift gift,String savedDate){this.gift=gift;this.savedDate=savedDate;}
    public Gift getGift(){return gift;}
    public String getSavedDate(){return savedDate;}
}
