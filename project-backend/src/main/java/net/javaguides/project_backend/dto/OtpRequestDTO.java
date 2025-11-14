package net.javaguides.project_backend.dto;

// Dùng cho request body của verifyEmailChangeOtp
public class OtpRequestDTO {
    private String otp;

    public String getOtp() { 
        return otp; 
    }
    
    public void setOtp(String otp) { 
        this.otp = otp; 
    }
}