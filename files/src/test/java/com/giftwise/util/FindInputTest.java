package com.giftwise.util;
import com.giftwise.model.Option;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
class FindInputTest {
    private final List<Option> options=List.of(new Option(1,"Example"));
    @Test void valid(){assertEquals(23,FindInput.parse("23","1",new String[]{"1"},options,options).getAge());}
    @Test void invalid(){assertThrows(IllegalArgumentException.class,()->FindInput.parse("-1","1",new String[]{"1"},options,options));assertThrows(IllegalArgumentException.class,()->FindInput.parse("121","1",new String[]{"1"},options,options));assertThrows(IllegalArgumentException.class,()->FindInput.parse("23","2",new String[]{"1"},options,options));assertThrows(IllegalArgumentException.class,()->FindInput.parse("23","1",new String[]{"99"},options,options));assertThrows(IllegalArgumentException.class,()->FindInput.parse("23","1",null,options,options));}
    @Test void jsonEscaping(){assertEquals("\"a\\\"b\\n\"",Json.quote("a\"b\n"));}
}
