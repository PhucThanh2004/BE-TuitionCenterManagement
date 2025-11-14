package net.javaguides.project_backend.dto;

// Dùng cho response của updateProfile
public class UpdateProfileResponseDTO {
    private boolean requireOtp;
    private String message;
    
    public UpdateProfileResponseDTO(boolean requireOtp, String message) {
        this.requireOtp = requireOtp;
        this.message = message;
    }
    
    // Getters and Setters
    public boolean isRequireOtp() { 
        return requireOtp; 
    }
    
    public void setRequireOtp(boolean requireOtp) { 
        this.requireOtp = requireOtp; 
    }
    
    public String getMessage() { 
        return message; 
    }
    
    public void setMessage(String message) { 
        this.message = message; 
    }
}