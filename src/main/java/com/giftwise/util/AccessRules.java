package com.giftwise.util;
public final class AccessRules {
    private AccessRules(){}
    public static String requiredRole(String path){
        if(path.equals("/admin")||path.startsWith("/admin/"))return "ADMIN";
        if(path.equals("/find")||path.equals("/saved")||path.startsWith("/api/"))return "USER";
        return null;
    }
    public static boolean allowed(String path,String role){String needed=requiredRole(path);return needed==null||needed.equals(role);}
}
