package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.auth.LoginRequest;
import calogerorampanti.backender101_esercizio9.dtos.requests.auth.RegisterRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.auth.LoginResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.auth.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);
}
