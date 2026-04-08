package com.nextcommunity.nextlearn.services.auth;

import com.nextcommunity.nextlearn.dto.AuthDtos;
import com.nextcommunity.nextlearn.entity.Employe;
import com.nextcommunity.nextlearn.entity.Utilisateur;
import com.nextcommunity.nextlearn.repository.EmployeRepository;
import com.nextcommunity.nextlearn.repository.UtilisateurRepository;
import com.nextcommunity.nextlearn.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UtilisateurRepository utilisateurRepo;
    private final EmployeRepository employeRepo;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;

    public AuthDtos.LoginResponse login(AuthDtos.LoginRequest request) {
        Utilisateur user = utilisateurRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        if (!passwordEncoder.matches(request.getMotDePasse(), user.getMotDePasse())) {
            throw new RuntimeException("Mot de passe incorrect");
        }

        String token = jwtUtils.generateToken(user.getEmail(), user.getRole());
        return new AuthDtos.LoginResponse(token, user.getId(), user.getNom(), user.getRole());
    }

    public Utilisateur register(AuthDtos.RegisterRequest request) {
        if (utilisateurRepo.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email déjà utilisé");
        }

        Utilisateur user = Utilisateur.builder()
                .nom(request.getNom())
                .email(request.getEmail())
                .motDePasse(passwordEncoder.encode(request.getMotDePasse()))
                .role(request.getRole())
                .build();

        user = utilisateurRepo.save(user);

        if ("EMPLOYE".equals(request.getRole())) {
            Employe employe = Employe.builder()
                    .id(user.getId())
                    .utilisateur(user)
                    .posteId(request.getPosteId())
                    .serviceId(request.getServiceId())
                    .build();
            employeRepo.save(employe);
        }

        return user;
    }
}
