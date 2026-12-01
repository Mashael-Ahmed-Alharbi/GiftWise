package com.giftwise.dao;
import com.giftwise.config.Db;
import com.giftwise.model.User;
import com.giftwise.util.Passwords;
import java.sql.*;
public class UserDao {
    public boolean create(String name,String email,String password) throws SQLException {
        String sql="INSERT INTO users(full_name,email,password_hash,role) VALUES(?,?,?,'USER')";
        try(Connection c=Db.open();PreparedStatement p=c.prepareStatement(sql)) {
            p.setString(1,name);p.setString(2,email);p.setString(3,Passwords.hash(password));p.executeUpdate();return true;
        } catch(SQLIntegrityConstraintViolationException e){if(e.getErrorCode()==1062)return false;throw e;}
    }
    public User authenticate(String email,String password) throws SQLException {
        try(Connection c=Db.open();PreparedStatement p=c.prepareStatement("SELECT * FROM users WHERE email=?")) {
            p.setString(1,email);
            try(ResultSet r=p.executeQuery()) {
                if(!r.next()||!"ACTIVE".equals(r.getString("status"))||!Passwords.verify(password,r.getString("password_hash")))return null;
                return new User(r.getInt("user_id"),r.getString("full_name"),r.getString("email"),r.getString("role"),r.getString("status"));
            }
        }
    }
}
