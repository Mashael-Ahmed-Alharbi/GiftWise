package com.giftwise.util;
import com.giftwise.model.Option;
import java.util.*;
import java.math.BigDecimal;
import java.util.stream.Collectors;
public class GiftInput {
    public final String name,description;
    public final BigDecimal price;
    public final int minAge,maxAge;
    public final Set<Integer> interests,occasions;
    private GiftInput(String name,String description,BigDecimal price,int minAge,int maxAge,Set<Integer> interests,Set<Integer> occasions){this.name=name;this.description=description;this.price=price;this.minAge=minAge;this.maxAge=maxAge;this.interests=interests;this.occasions=occasions;}
    public static GiftInput parse(String name,String description,String price,String min,String max,String[] interests,String[] occasions,List<Option> validInterests,List<Option> validOccasions){
        if(name==null||name.isBlank()||name.trim().length()>120)throw new IllegalArgumentException("Enter a gift name of 1 to 120 characters.");
        if(description==null||description.isBlank()||description.trim().length()>1000)throw new IllegalArgumentException("Enter a description of 1 to 1000 characters.");
        if(price==null||!price.matches("[0-9]{1,6}(\\.[0-9]{1,2})?"))throw new IllegalArgumentException("Enter a valid price with up to two decimal places.");
        BigDecimal amount=new BigDecimal(price);if(amount.compareTo(new BigDecimal("100000"))>0)throw new IllegalArgumentException("Price cannot exceed 100000 SAR.");
        int a=age(min),b=age(max);if(a>b)throw new IllegalArgumentException("Minimum age must not exceed maximum age.");
        return new GiftInput(name.trim(),description.trim(),amount,a,b,ids(interests,validInterests,"interest"),ids(occasions,validOccasions,"occasion"));
    }
    private static int age(String v){try{int x=Integer.parseInt(v);if(x>=0&&x<=120)return x;}catch(NumberFormatException ignored){}throw new IllegalArgumentException("Age must be a whole number between 0 and 120.");}
    private static Set<Integer> ids(String[] values,List<Option> options,String label){Set<Integer> allowed=options.stream().map(Option::getId).collect(Collectors.toSet()),result=new LinkedHashSet<>();if(values==null||values.length==0||values.length>allowed.size())throw new IllegalArgumentException("Choose at least one valid "+label+".");for(String v:values){int x;try{x=Integer.parseInt(v);}catch(NumberFormatException e){throw new IllegalArgumentException("Invalid "+label+".");}if(!allowed.contains(x))throw new IllegalArgumentException("Invalid "+label+".");result.add(x);}return result;}
}
