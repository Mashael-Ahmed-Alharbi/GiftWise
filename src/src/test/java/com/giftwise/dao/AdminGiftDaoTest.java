package com.giftwise.dao;
import com.giftwise.util.GiftInput;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
class AdminGiftDaoTest {
    @Test void createEditDeleteWithLinks() throws Exception {
        Assumptions.assumeTrue(Boolean.getBoolean("giftwise.integration"));GiftDao read=new GiftDao();AdminGiftDao dao=new AdminGiftDao();int id=0;
        try{var i=read.interests();var o=read.occasions();id=dao.create(GiftInput.parse("Integration test gift","Temporary","50","10","90",new String[]{"1"},new String[]{"2"},i,o));assertEquals("Integration test gift",read.find(id).getName());assertTrue(read.find(id).getInterests().containsKey(1));assertTrue(dao.update(id,GiftInput.parse("Edited test gift","Temporary","60","10","90",new String[]{"2"},new String[]{"1"},i,o)));assertEquals("Edited test gift",read.find(id).getName());assertTrue(read.find(id).getInterests().containsKey(2));assertFalse(read.find(id).getInterests().containsKey(1));assertTrue(dao.delete(id));assertNull(read.find(id));}finally{if(id>0)dao.delete(id);}
    }
}
