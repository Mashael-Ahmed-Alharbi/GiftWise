package com.giftwise.util;
import com.giftwise.model.Option;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class GiftInputTest {
    private final List<Option> options=List.of(new Option(1,"Test"));
    private GiftInput parse(String price,String min,String max){return GiftInput.parse("Test gift","Description",price,min,max,new String[]{"1"},new String[]{"1"},options,options);}
    @Test void valid(){assertEquals("Test gift",parse("20.50","1","90").name);}
    @Test void invalid(){assertThrows(IllegalArgumentException.class,()->parse("-1","1","90"));assertThrows(IllegalArgumentException.class,()->parse("20","90","1"));assertThrows(IllegalArgumentException.class,()->parse("20","0","121"));assertThrows(IllegalArgumentException.class,()->parse("20.123","1","90"));}
}
