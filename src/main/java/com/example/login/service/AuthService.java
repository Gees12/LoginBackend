package com.example.login.service;

import com.example.login.dto.LoginDto;
import com.example.login.dto.RegisterDto;

public interface AuthService {
    String login(LoginDto loginDto);
    String register(RegisterDto registerDto);
}
