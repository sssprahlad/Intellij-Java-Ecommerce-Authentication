package com.Ecommerce.services.auth;

import com.Ecommerce.dto.SignupRequest;
import com.Ecommerce.dto.UserDto;

public interface AuthService {
    UserDto createUser(SignupRequest signupRequest);

    Boolean hasUserWithEmail(String email);
}
