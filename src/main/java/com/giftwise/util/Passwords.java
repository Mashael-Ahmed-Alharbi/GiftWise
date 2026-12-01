package com.giftwise.util;
import java.security.*;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
public final class Passwords {
    private static final int ITERATIONS=310000;
    private Passwords(){}
    public static String hash(String password){
        byte[] salt=new byte[16]; new SecureRandom().nextBytes(salt);
        return "pbkdf2$"+ITERATIONS+"$"+Base64.getEncoder().encodeToString(salt)+"$"+Base64.getEncoder().encodeToString(derive(password,salt,ITERATIONS));
    }
    public static boolean verify(String password,String stored){
        if(password==null||stored==null||password.length()>128)return false;
        try {
            String[] p=stored.split("\\$");
            if(p.length!=4||!p[0].equals("pbkdf2"))return false;
            int rounds=Integer.parseInt(p[1]); if(rounds<100000||rounds>1000000)return false;
            byte[] salt=Base64.getDecoder().decode(p[2]), expected=Base64.getDecoder().decode(p[3]);
            return salt.length>=16&&expected.length==32&&MessageDigest.isEqual(expected,derive(password,salt,rounds));
        } catch(IllegalArgumentException e){return false;}
    }
    private static byte[] derive(String password,byte[] salt,int rounds){
        PBEKeySpec spec=new PBEKeySpec(password.toCharArray(),salt,rounds,256);
        try{return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();}
        catch(GeneralSecurityException e){throw new IllegalStateException(e);} finally{spec.clearPassword();}
    }
}
