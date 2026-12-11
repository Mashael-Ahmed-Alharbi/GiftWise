package com.giftwise.dao;
import com.giftwise.config.Db;
import com.giftwise.util.GiftInput;
import java.sql.*;
import java.util.*;
public class AdminGiftDao {
    public int create(GiftInput gift) throws SQLException {
        try(Connection c=Db.open()) {c.setAutoCommit(false);try(PreparedStatement p=c.prepareStatement("INSERT INTO gifts(gift_name,description,price,min_age,max_age) VALUES(?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
            fields(p,gift);p.executeUpdate();int id;try(ResultSet r=p.getGeneratedKeys()){if(!r.next())throw new SQLException("No generated key");id=r.getInt(1);}links(c,id,gift);c.commit();return id;
        }catch(SQLException|RuntimeException e){c.rollback();throw e;}}
    }
    public boolean update(int id,GiftInput gift) throws SQLException {
        try(Connection c=Db.open()){c.setAutoCommit(false);try(PreparedStatement p=c.prepareStatement("UPDATE gifts SET gift_name=?,description=?,price=?,min_age=?,max_age=? WHERE gift_id=?")){
            fields(p,gift);p.setInt(6,id);if(p.executeUpdate()==0){try(PreparedStatement check=c.prepareStatement("SELECT gift_id FROM gifts WHERE gift_id=? FOR UPDATE")){check.setInt(1,id);try(ResultSet r=check.executeQuery()){if(!r.next()){c.rollback();return false;}}}}
            try(PreparedStatement i=c.prepareStatement("DELETE FROM gift_interests WHERE gift_id=?");PreparedStatement o=c.prepareStatement("DELETE FROM gift_occasions WHERE gift_id=?")){i.setInt(1,id);i.executeUpdate();o.setInt(1,id);o.executeUpdate();}links(c,id,gift);c.commit();return true;
        }catch(SQLException|RuntimeException e){c.rollback();throw e;}}
    }
    public boolean delete(int id) throws SQLException {try(Connection c=Db.open();PreparedStatement p=c.prepareStatement("DELETE FROM gifts WHERE gift_id=?")){p.setInt(1,id);return p.executeUpdate()==1;}}
    private void fields(PreparedStatement p,GiftInput g) throws SQLException{p.setString(1,g.name);p.setString(2,g.description);p.setBigDecimal(3,g.price);p.setInt(4,g.minAge);p.setInt(5,g.maxAge);}
    private void links(Connection c,int id,GiftInput g) throws SQLException{
        try(PreparedStatement p=c.prepareStatement("INSERT INTO gift_interests(gift_id,interest_id) VALUES(?,?)")){for(int i:g.interests){p.setInt(1,id);p.setInt(2,i);p.addBatch();}p.executeBatch();}
        try(PreparedStatement p=c.prepareStatement("INSERT INTO gift_occasions(gift_id,occasion_id) VALUES(?,?)")){for(int i:g.occasions){p.setInt(1,id);p.setInt(2,i);p.addBatch();}p.executeBatch();}
    }
    public Map<String,Integer> counts() throws SQLException{
        Map<String,Integer> result=new LinkedHashMap<>();try(Connection c=Db.open();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT (SELECT COUNT(*) FROM gifts),(SELECT COUNT(*) FROM interests),(SELECT COUNT(*) FROM occasions),(SELECT COUNT(*) FROM users WHERE role='USER'),(SELECT COUNT(*) FROM saved_gifts)")){r.next();String[] keys={"gifts","interests","occasions","users","saved"};for(int i=0;i<keys.length;i++)result.put(keys[i],r.getInt(i+1));}return result;
    }
}
