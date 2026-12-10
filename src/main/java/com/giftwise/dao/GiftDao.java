package com.giftwise.dao;
import com.giftwise.config.Db;
import com.giftwise.model.*;
import java.sql.*;
import java.util.*;
public class GiftDao {
    public List<Gift> findAll() throws SQLException {
        Map<Integer,Gift> gifts=new LinkedHashMap<>();
        try(Connection c=Db.open();Statement s=c.createStatement()) {
            try(ResultSet r=s.executeQuery("SELECT * FROM gifts ORDER BY gift_id")){while(r.next()){Gift g=read(r);gifts.put(g.getId(),g);}}
            try(ResultSet r=s.executeQuery("SELECT gi.gift_id,i.interest_id,i.interest_name FROM gift_interests gi JOIN interests i ON i.interest_id=gi.interest_id ORDER BY i.interest_id")){while(r.next()){Gift g=gifts.get(r.getInt(1));if(g!=null)g.getInterests().put(r.getInt(2),r.getString(3));}}
            try(ResultSet r=s.executeQuery("SELECT go.gift_id,o.occasion_id,o.occasion_name FROM gift_occasions go JOIN occasions o ON o.occasion_id=go.occasion_id ORDER BY o.occasion_id")){while(r.next()){Gift g=gifts.get(r.getInt(1));if(g!=null)g.getOccasions().put(r.getInt(2),r.getString(3));}}
        }return new ArrayList<>(gifts.values());
    }
    public Gift find(int id) throws SQLException {return findAll().stream().filter(g->g.getId()==id).findFirst().orElse(null);}
    public static Gift read(ResultSet r) throws SQLException {return new Gift(r.getInt("gift_id"),r.getString("gift_name"),r.getString("description"),r.getBigDecimal("price"),r.getInt("min_age"),r.getInt("max_age"));}
    public List<Option> interests() throws SQLException {return options("SELECT interest_id,interest_name FROM interests ORDER BY interest_id");}
    public List<Option> occasions() throws SQLException {return options("SELECT occasion_id,occasion_name FROM occasions ORDER BY occasion_id");}
    private List<Option> options(String sql) throws SQLException {List<Option> list=new ArrayList<>();try(Connection c=Db.open();Statement s=c.createStatement();ResultSet r=s.executeQuery(sql)){while(r.next())list.add(new Option(r.getInt(1),r.getString(2)));}return list;}
}
