package com.giftwise.config;
import java.io.InputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;
public final class Db {
    private static final Properties settings = new Properties();
    static {
        try (InputStream in = Db.class.getResourceAsStream("/db.properties")) {
            if (in == null) throw new IOException("db.properties missing");
            settings.load(in);
            try (InputStream local = Db.class.getResourceAsStream("/db-local.properties")) {
                if (local != null) settings.load(local);
            }
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (IOException | ClassNotFoundException e) { throw new ExceptionInInitializerError(e); }
    }
    private Db() {}
    private static String value(String env, String key) {
        String v = System.getenv(env);
        return v == null ? settings.getProperty(key) : v;
    }
    public static Connection open() throws SQLException {
        return DriverManager.getConnection(value("GIFTWISE_DB_URL","db.url"), value("GIFTWISE_DB_USER","db.user"), value("GIFTWISE_DB_PASSWORD","db.password"));
    }
}
