package com.giftwise.model;
import java.math.BigDecimal;
import java.util.*;
public class Gift {
    private final int id,minAge,maxAge;
    private final String name,description;
    private final BigDecimal price;
    private final Map<Integer,String> interests = new LinkedHashMap<>(), occasions = new LinkedHashMap<>();
    public Gift(int id,String name,String description,BigDecimal price,int minAge,int maxAge) {
        this.id=id; this.name=name; this.description=description; this.price=price; this.minAge=minAge; this.maxAge=maxAge;
    }
    public int getId(){return id;}
    public String getName(){return name;}
    public String getDescription(){return description;}
    public BigDecimal getPrice(){return price;}
    public int getMinAge(){return minAge;}
    public int getMaxAge(){return maxAge;}
    public Map<Integer,String> getInterests(){return interests;}
    public Map<Integer,String> getOccasions(){return occasions;}
    public String getInterestNames(){return String.join(", ",interests.values());}
    public String getOccasionNames(){return String.join(", ",occasions.values());}
}
