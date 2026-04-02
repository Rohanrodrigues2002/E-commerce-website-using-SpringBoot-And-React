package com.ecommerce.Backend.service;


import com.ecommerce.Backend.dto.AuthenticationResult;
import com.ecommerce.Backend.dto.UserResponse;
import com.ecommerce.Backend.security.jwt.LoginRequest;
import com.ecommerce.Backend.security.request.SignupRequest;
import com.ecommerce.Backend.security.response.MessageResponse;
import com.ecommerce.Backend.security.response.UserInfoResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface AuthService {

    AuthenticationResult login(LoginRequest loginRequest);

    ResponseEntity<MessageResponse> register(SignupRequest signUpRequest);

    UserInfoResponse getCurrentUserDetails(Authentication authentication);

    ResponseCookie logoutUser();

    UserResponse getAllSellers(Pageable pageable);
}
