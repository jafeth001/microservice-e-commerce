package com.ecommerce.user_service.service.ServiceIMPL;

import com.ecommerce.user_service.dto.PasswordResetRequest;
import com.ecommerce.user_service.dtos.LoginRequest;
import com.ecommerce.user_service.dtos.PasswordResetConfirmRequest;
import com.ecommerce.user_service.dtos.RegisterRequest;
import com.ecommerce.user_service.repository.UserRepository;
import com.ecommerce.user_service.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceIMPL implements AuthenticationService {
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    @Override
    public Object register(RegisterRequest request) {
        return null;
    }

    @Override
    public Object login(LoginRequest request) {
        return null;
    }

    @Override
    public Object activateAccount(String token) {
        return null;
    }

    @Override
    public Object requestPasswordReset(PasswordResetRequest request) {
        return null;
    }

    @Override
    public Object resetPassword(PasswordResetConfirmRequest request) {
        return null;
    }
}
