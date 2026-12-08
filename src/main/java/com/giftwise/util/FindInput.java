package com.giftwise.util;
import com.giftwise.model.Option;
import java.util.*;
import java.util.stream.Collectors;
public class FindInput {
    private final int age,occasion;
    private final Set<Integer> interests;
    private FindInput(int age,int occasion,Set<Integer> interests){this.age=age;this.occasion=occasion;this.interests=interests;}
    public int getAge(){return age;}
    public int getOccasion(){return occasion;}
    public Set<Integer> getInterests(){return interests;}
    public static FindInput parse(String age,String occasion,String[] interests,List<Option> validOccasions,List<Option> validInterests){
        int a=number(age,"Enter a whole-number age between 0 and 120.");if(a<0||a>120)throw new IllegalArgumentException("Enter an age between 0 and 120.");
        int o=number(occasion,"Choose a valid occasion.");if(validOccasions.stream().noneMatch(x->x.getId()==o))throw new IllegalArgumentException("Choose a valid occasion.");
        Set<Integer> ids=validInterests.stream().map(Option::getId).collect(Collectors.toSet());Set<Integer> selected=new LinkedHashSet<>();
        if(interests==null||interests.length==0||interests.length>ids.size())throw new IllegalArgumentException("Choose at least one valid interest.");
        for(String value:interests){int id=number(value,"Choose valid interests.");if(!ids.contains(id))throw new IllegalArgumentException("Choose valid interests.");selected.add(id);}
        return new FindInput(a,o,selected);
    }
    private static int number(String s,String error){try{return Integer.parseInt(s);}catch(NumberFormatException e){throw new IllegalArgumentException(error);}}
}
