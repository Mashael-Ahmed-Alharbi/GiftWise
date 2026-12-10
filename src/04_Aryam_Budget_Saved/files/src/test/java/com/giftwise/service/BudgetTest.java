package com.giftwise.service;
import com.giftwise.model.Gift;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
class BudgetTest {
    @Test void priceBoundary(){Gift g=new Gift(1,"Gift","Description",new BigDecimal("150.00"),0,120);assertTrue(BudgetFilter.within(BudgetFilter.parse("150")).test(g));assertFalse(BudgetFilter.within(BudgetFilter.parse("149.99")).test(g));assertTrue(BudgetFilter.within(BudgetFilter.parse("")).test(g));}
    @Test void invalidBudget(){assertThrows(IllegalArgumentException.class,()->BudgetFilter.parse("-1"));assertThrows(IllegalArgumentException.class,()->BudgetFilter.parse("1.234"));assertThrows(IllegalArgumentException.class,()->BudgetFilter.parse("100001"));assertThrows(IllegalArgumentException.class,()->BudgetFilter.parse("abc"));assertNull(BudgetFilter.parse(null));}
}
