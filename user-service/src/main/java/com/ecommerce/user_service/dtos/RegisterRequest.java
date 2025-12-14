package com.ecommerce.user_service.dtos;

import com.ecommerce.user_service.enums.USER_Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterRequest {
    private String username;
    private String email;
    private String password;
    private USER_Role role;
}
