package com.mfa;

import org.junit.Test;
import static org.junit.Assert.*;

public class MainAppTest {

    @Test
    public void testAuthenticateSuccess() {
        MainApp.users.put("admin", "1234");
        assertTrue(MainApp.authenticate("admin", "1234"));
    }

    @Test
    public void testAuthenticateFail() {
        MainApp.users.put("admin", "1234");
        assertFalse(MainApp.authenticate("admin", "wrong"));
    }

    @Test
    public void testGenerateOTP() {
        int otp = MainApp.generateOTP();
        assertTrue(otp >= 1000 && otp <= 9999);
    }

    @Test
    public void testOTPVerification() {
        String user = "admin";
        int otp = 1234;

        MainApp.otpStore.put(user, otp);
        MainApp.otpTime.put(user, System.currentTimeMillis());

        assertTrue(MainApp.isOtpValid(user, 1234));
    }

    @Test
    public void testOTPExpiry() {
        String user = "admin";
        int otp = 1234;

        MainApp.otpStore.put(user, otp);
        MainApp.otpTime.put(user, System.currentTimeMillis() - 31000);

        assertFalse(MainApp.isOtpValid(user, 1234));
    }
}