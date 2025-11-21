package cl.milsabores.milsabores.controller;

import cl.milsabores.milsabores.response.ApiResponse;
import cl.milsabores.milsabores.dto.*;
import cl.milsabores.milsabores.model.User;
import cl.milsabores.milsabores.repository.UserRepository;
import cl.milsabores.milsabores.security.CustomUserDetails;
import cl.milsabores.milsabores.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@Validated
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    @Autowired
    public AuthController(AuthenticationManager authenticationManager,
                          UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtTokenProvider tokenProvider) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody UserCreateDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, "El email ya está en uso"));
        }

        User u = User.builder()
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .edad(dto.getEdad())
                .telefono(dto.getTelefono())
                .region(dto.getRegion())
                .comuna(dto.getComuna())
                .isAdmin(false)
                .build();

        User saved = userRepository.save(u);

        String token = tokenProvider.generateTokenFromEmail(saved.getEmail());
        UserDTO userDto = UserDTO.builder()
                .id(saved.getId())
                .nombre(saved.getNombre())
                .email(saved.getEmail())
                .edad(saved.getEdad())
                .telefono(saved.getTelefono())
                .region(saved.getRegion())
                .comuna(saved.getComuna())
                .isAdmin(saved.isAdmin())
                .build();

        AuthResponseDTO resp = new AuthResponseDTO(token, "Bearer", userDto);
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequestDTO request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);
            String token = tokenProvider.generateToken(authentication);
            CustomUserDetails principal = (CustomUserDetails) authentication.getPrincipal();
            UserDTO userDto = UserDTO.builder()
                    .id(principal.getId())
                    .nombre(principal.getNombre())
                    .email(principal.getEmail())
                    .isAdmin(principal.isAdmin())
                    .build();
            return ResponseEntity.ok(new AuthResponseDTO(token, "Bearer", userDto));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body(new ApiResponse(false, "Credenciales inválidas"));
        }
    }
}