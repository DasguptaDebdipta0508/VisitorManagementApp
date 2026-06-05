package com.dd.admin.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDTO {
    private String username;
    private String password;
    @Override
    public String toString() {
        // 🔒 This ensures that if anyone logs this object, the password is hidden
        return "LoginRequestDTO(username=" + username + ", password=********)";
    }
}