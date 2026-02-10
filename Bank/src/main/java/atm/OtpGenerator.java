package atm;

import java.util.Random;

class OtpGenerator {
    private static int currentOtp;

    public static void generateAndDisplayOtp() {
        Random random = new Random();
        currentOtp = 1000 + random.nextInt(9000); // Generate a 4-digit number between 1000 and 9999
        System.out.println("A one-time password (OTP) has been sent to your registered mobile number: " + currentOtp);
    }

    public static boolean verifyOtp(int enteredOtp) {
        return currentOtp == enteredOtp;
    }
}
