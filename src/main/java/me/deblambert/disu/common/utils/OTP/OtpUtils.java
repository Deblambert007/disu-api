package me.deblambert.disu.common.utils.OTP;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class OtpUtils {

    public Integer generateOtp() {
        Random random = new Random();
        return 100000 + random.nextInt(900000);
    }

}
