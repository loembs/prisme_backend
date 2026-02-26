package prisme.media.prisme_back.services.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import prisme.media.prisme_back.services.EmailService;
import prisme.media.prisme_back.services.OtpService;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    private final EmailService emailService;
    private final Map<String, OtpEntry> otpStore = new ConcurrentHashMap<>();
    private static final int OTP_EXPIRY_MINUTES = 10;
    private static final int OTP_LENGTH = 6;

    @Override
    public void generateAndSendOtp(String email, String purpose) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        String code = generateCode();
        otpStore.put(key(email, purpose), new OtpEntry(code, System.currentTimeMillis() + OTP_EXPIRY_MINUTES * 60 * 1000L));
        emailService.sendOtpCode(email, code);
    }

    @Override
    public boolean verifyOtp(String email, String code, String purpose) {
        if (email == null || code == null || purpose == null) return false;
        String k = key(email, purpose);
        OtpEntry entry = otpStore.get(k);
        if (entry == null || entry.expiry < System.currentTimeMillis()) {
            otpStore.remove(k);
            return false;
        }
        if (entry.code.equals(code)) {
            otpStore.remove(k);
            return true;
        }
        return false;
    }

    private String key(String email, String purpose) {
        return email.trim().toLowerCase() + ":" + purpose;
    }

    private String generateCode() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < OTP_LENGTH; i++) {
            sb.append((int) (Math.random() * 10));
        }
        return sb.toString();
    }

    private record OtpEntry(String code, long expiry) {}
}
