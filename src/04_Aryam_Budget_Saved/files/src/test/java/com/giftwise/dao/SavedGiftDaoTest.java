package com.giftwise.dao;
import com.giftwise.config.Db;
import org.junit.jupiter.api.*;
import java.sql.*;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
class SavedGiftDaoTest {
    @Test void savesNoDuplicatesAndIsPrivate() throws Exception {
        Assumptions.assumeTrue(Boolean.getBoolean("giftwise.integration"));String a="giftwise.member."+UUID.randomUUID()+"@gmail.com",b="giftwise.member."+UUID.randomUUID()+"@gmail.com";UserDao users=new UserDao();SavedGiftDao dao=new SavedGiftDao();
        try{users.create("Member A",a,"Password!26");users.create("Member B",b,"Password!26");int x=users.authenticate(a,"Password!26").getId(),y=users.authenticate(b,"Password!26").getId();assertTrue(dao.save(x,1));assertFalse(dao.save(x,1));assertEquals(1,dao.list(x).size());assertTrue(dao.list(y).isEmpty());assertFalse(dao.remove(y,1));assertTrue(dao.remove(x,1));assertTrue(dao.list(x).isEmpty());}
        finally{try(Connection c=Db.open();PreparedStatement p=c.prepareStatement("DELETE FROM users WHERE email IN (?,?)")){p.setString(1,a);p.setString(2,b);p.executeUpdate();}}
    }
}
