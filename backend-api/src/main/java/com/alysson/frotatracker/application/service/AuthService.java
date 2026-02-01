package com.alysson.frotatracker.application.service;

import com.alysson.frotatracker.application.dto.AuthResponse;
import com.alysson.frotatracker.application.dto.LoginRequest;
import com.alysson.frotatracker.application.dto.RegisterRequest;
import com.alysson.frotatracker.domain.enums.Role;
import com.alysson.frotatracker.domain.model.User;
import com.alysson.frotatracker.domain.ports.out.UserRepositoryPort;
import com.alysson.frotatracker.infrastructure.config.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepositoryPort userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    /**
     * Registra um novo usuário
     */
    public AuthResponse register(RegisterRequest request) {
        log.info("Tentando registrar usuário: {}", request.email());

        // Verifica se email já existe
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email já cadastrado: " + request.email());
        }

        // Cria o usuário com senha encriptada
        User user = new User(
                request.name(),
                request.email(),
                passwordEncoder.encode(request.password()),
                Role.USER // Usuários novos são USER por padrão
        );

        // Salva no banco
        User savedUser = userRepository.save(user);
        log.info("Usuário registrado com sucesso: {}", savedUser.getEmail());

        // Gera token JWT
        String token = jwtService.generateToken(savedUser);

        return new AuthResponse(
                token,
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    /**
     * Autentica um usuário existente
     */
    public AuthResponse login(LoginRequest request) {
        log.info("Tentando autenticar usuário: {}", request.email());

        try {
            // Autentica usando Spring Security
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.email(),
                            request.password()
                    )
            );
        } catch (BadCredentialsException e) {
            log.warn("Credenciais inválidas para: {}", request.email());
            throw new BadCredentialsException("Email ou senha inválidos");
        }

        // Busca o usuário
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));

        log.info("Usuário autenticado com sucesso: {}", user.getEmail());

        // Gera token JWT
        String token = jwtService.generateToken(user);

        return new AuthResponse(
                token,
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }
}
