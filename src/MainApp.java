package com.mfa;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class MainApp {

    static Map<String, String> users = new HashMap<>();
    static Map<String, Integer> otpStore = new HashMap<>();
    static Map<String, Long> otpTime = new HashMap<>();

    public static void main(String[] args) {

        users.put("admin", "1234");

        Scanner sc = new Scanner(System.in);

        System.out.println("===== MFA Authentication System =====");

        int attempts = 3;
        String username = "";

        // 🔐 Login attempts
        while (attempts > 0) {

            System.out.print("Enter Username: ");
            username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            if (authenticate(username, password)) {
                break;
            } else {
                attempts--;
                System.out.println("Invalid credentials ❌ Attempts left: " + attempts);
            }
        }

        if (attempts == 0) {
            System.out.println("Too many failed attempts 🚫 Access Blocked");
            return;
        }

        System.out.println("\nLogin successful!");

        // ⏱️ Generate OTP
        int otp = generateOTP();
        otpStore.put(username, otp);
        otpTime.put(username, System.currentTimeMillis());

        System.out.println("Generated OTP: " + otp);

        // 🔐 OTP verification
        System.out.print("Enter OTP: ");
        int userOtp = sc.nextInt();

        if (isOtpValid(username, userOtp)) {
            System.out.println("Access Granted ✅");
        } else {
            System.out.println("OTP Expired or Invalid ❌ Access Denied");
        }

        sc.close();
    }

    public static boolean authenticate(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }

    public static int generateOTP() {
        Random rand = new Random();
        return 1000 + rand.nextInt(9000);
    }

    public static boolean isOtpValid(String username, int otp) {

        if (!otpStore.containsKey(username)) return false;

        int storedOtp = otpStore.get(username);
        long generatedTime = otpTime.get(username);

        long currentTime = System.currentTimeMillis();

        // 30 seconds expiry
        if ((currentTime - generatedTime) > 30000) {
            return false;
        }

        return storedOtp == otp;
    }
}