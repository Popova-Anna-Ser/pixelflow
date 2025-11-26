package com.pixelflow.game.dto.request;

import lombok.Data;

@Data
public class AuthRequestDTO {
    private String userName;
    private String password;
    private String role;
}
