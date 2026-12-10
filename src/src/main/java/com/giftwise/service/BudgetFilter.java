package com.giftwise.service;
import com.giftwise.model.Gift;
import java.math.BigDecimal;
import java.util.function.Predicate;
public final class BudgetFilter {
    private BudgetFilter(){}
    public static BigDecimal parse(String value){
        if(value==null||value.isBlank())return null;
        if(!value.matches("[0-9]{1,6}(\\.[0-9]{1,2})?"))throw new IllegalArgumentException("Enter a budget from 0 to 100000 SAR, with up to two decimal places.");
        BigDecimal amount=new BigDecimal(value);if(amount.compareTo(new BigDecimal("100000"))>0)throw new IllegalArgumentException("Budget cannot exceed 100000 SAR.");return amount;
    }
    public static Predicate<Gift> within(BigDecimal maximum){return g->maximum==null||g.getPrice().compareTo(maximum)<=0;}
}
