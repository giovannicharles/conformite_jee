package com.nextcommunity.nextlearn.dto;

import lombok.Data;

// ---- Auth DTOs ----
public class AuthDtos {

    @Data
    public static class LoginRequest {
        private String email;
        private String motDePasse;
    }

    @Data
    public static class LoginResponse {
        private String token;
        private Long userId;
        private String nom;
        private String role;

        public LoginResponse(String token, Long userId, String nom, String role) {
            this.token = token;
            this.userId = userId;
            this.nom = nom;
            this.role = role;
        }
    }

    @Data
    public static class RegisterRequest {
        private String nom;
        private String email;
        private String motDePasse;
        private String role;
        // Champs optionnels pour les employés
        private Long posteId;
        private Long serviceId;
    }
}