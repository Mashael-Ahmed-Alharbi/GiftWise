package com.giftwise.dao;
import com.giftwise.config.Db;
import org.junit.jupiter.api.*;
import java.sql.*;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
class UserDaoTest {
    @Test void registerAuthenticateAndRejectDuplicate() throws Exception {
        Assumptions.assumeTrue(Boolean.getBoolean("giftwise.integration"));String email="giftwise.member."+UUID.randomUUID()+"@gmail.com";UserDao dao=new UserDao();
        try {assertTrue(dao.create("New Member",email,"Password!26"));assertFalse(dao.create("New Member",email,"Password!26"));assertEquals("USER",dao.authenticate(email,"Password!26").getRole());assertNull(dao.authenticate(email,"bad"));}
        finally {try(Connection c=Db.open();PreparedStatement p=c.prepareStatement("DELETE FROM users WHERE email=?")){p.setString(1,email);p.executeUpdate();}}
    }
}
