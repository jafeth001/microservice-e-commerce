package com.ecommerce.user_service.service;

import com.ecommerce.user_service.dto.PasswordResetRequest;
import com.ecommerce.user_service.dtos.LoginRequest;
import com.ecommerce.user_service.dtos.PasswordResetConfirmRequest;
import com.ecommerce.user_service.dtos.RegisterRequest;

public interface AuthenticationService {
    Object register(RegisterRequest request);

    Object login(LoginRequest request);

    Object activateAccount(String token);

    Object requestPasswordReset(PasswordResetRequest request);

    Object resetPassword(PasswordResetConfirmRequest request);
}
