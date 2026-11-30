package com.giftwise.config;
import org.junit.jupiter.api.*;
import java.sql.*;
import static org.junit.jupiter.api.Assertions.*;
class DatabaseTest {
    @BeforeEach void enabled(){Assumptions.assumeTrue(Boolean.getBoolean("giftwise.integration"));}
    @Test void connectsAndSeedExists() throws Exception {
        try(Connection c=Db.open();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT COUNT(*) FROM gifts")) {assertTrue(r.next());assertTrue(r.getInt(1)>=84);}
    }
    @Test void sevenTablesExist() throws Exception {
        try(Connection c=Db.open();PreparedStatement s=c.prepareStatement("SELECT COUNT(*) FROM information_schema.tables WHERE table_schema=DATABASE() AND table_name IN ('users','gifts','interests','occasions','gift_interests','gift_occasions','saved_gifts')");ResultSet r=s.executeQuery()) {r.next();assertEquals(7,r.getInt(1));}
    }
    @Test void rejectsInvalidForeignKey() throws Exception {
        try(Connection c=Db.open();PreparedStatement s=c.prepareStatement("INSERT INTO gift_interests(gift_id,interest_id) VALUES(-1,-1)")) {assertThrows(SQLIntegrityConstraintViolationException.class,s::executeUpdate);}
    }
}
