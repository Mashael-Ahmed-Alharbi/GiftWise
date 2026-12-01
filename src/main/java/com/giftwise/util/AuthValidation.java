package com.giftwise.util;
import java.util.Locale;
public final class AuthValidation {
    private AuthValidation(){}
    public static String email(String s){return s==null?"":s.trim().toLowerCase(Locale.ROOT);}
    public static boolean validEmail(String s){return s!=null&&s.length()<=150&&s.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+");}
    public static String registrationError(String name,String email,String password){
        if(name==null||name.trim().length()<2||name.trim().length()>100)return "Enter a name of 2 to 100 characters.";
        if(!validEmail(email))return "Enter a valid email address.";
        if(password==null||password.length()<8||password.length()>128)return "Password must contain 8 to 128 characters.";
        return null;
    }
}
