package prisme.media.prisme_back.services;

public interface OtpService {
    void generateAndSendOtp(String email, String purpose);
    boolean verifyOtp(String email, String code, String purpose);
}
