package com.giftwise.util;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AuthTest {
    @Test void saltedPasswords(){String a=Passwords.hash("Sample!123"),b=Passwords.hash("Sample!123");assertNotEquals(a,b);assertTrue(Passwords.verify("Sample!123",a));assertFalse(Passwords.verify("wrong",a));assertFalse(Passwords.verify("Sample!123","bad"));}
    @Test void registrationValidation(){assertNull(AuthValidation.registrationError("Noura","noura@example.com","Sample!123"));assertNotNull(AuthValidation.registrationError("N","bad","123"));assertNotNull(AuthValidation.registrationError("Noura","bad","Sample!123"));assertNotNull(AuthValidation.registrationError("Noura","noura@example.com","123"));}
    @Test void permissions(){assertTrue(AccessRules.allowed("/admin/gifts","ADMIN"));assertFalse(AccessRules.allowed("/admin/gifts","USER"));assertFalse(AccessRules.allowed("/saved",null));assertTrue(AccessRules.allowed("/find","USER"));assertFalse(AccessRules.allowed("/find","ADMIN"));}
}
