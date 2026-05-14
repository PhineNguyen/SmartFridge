package com.tienproject.smartfridge.dto;

import lombok.*;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class UserResponse {
    private Long userId;
    private String username;
    private String email;
}