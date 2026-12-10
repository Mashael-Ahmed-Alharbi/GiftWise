package com.giftwise.dao;
import com.giftwise.config.Db;
import com.giftwise.model.*;
import java.sql.*;
import java.util.*;
public class SavedGiftDao {
    public boolean save(int userId,int giftId) throws SQLException {
        try(Connection c=Db.open();PreparedStatement p=c.prepareStatement("INSERT INTO saved_gifts(user_id,gift_id) VALUES(?,?)")){
            p.setInt(1,userId);p.setInt(2,giftId);return p.executeUpdate()==1;
        }catch(SQLIntegrityConstraintViolationException e){if(e.getErrorCode()==1062)return false;throw e;}
    }
    public boolean remove(int userId,int giftId) throws SQLException {
        try(Connection c=Db.open();PreparedStatement p=c.prepareStatement("DELETE FROM saved_gifts WHERE user_id=? AND gift_id=?")){p.setInt(1,userId);p.setInt(2,giftId);return p.executeUpdate()==1;}
    }
    public List<SavedGift> list(int userId) throws SQLException {
        List<SavedGift> result=new ArrayList<>();String sql="SELECT g.*,s.saved_date FROM saved_gifts s JOIN gifts g ON s.gift_id=g.gift_id WHERE s.user_id=? ORDER BY s.saved_date DESC,g.gift_id";
        try(Connection c=Db.open();PreparedStatement p=c.prepareStatement(sql)){p.setInt(1,userId);try(ResultSet r=p.executeQuery()){while(r.next())result.add(new SavedGift(GiftDao.read(r),r.getTimestamp("saved_date").toLocalDateTime().toLocalDate().toString()));}}return result;
    }
}
