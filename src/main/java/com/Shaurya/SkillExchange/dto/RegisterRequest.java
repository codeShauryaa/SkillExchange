package com.Shaurya.SkillExchange.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    public String level;
    private String name;
    private String email;
    private String password;
    private String skill;
    private String language;
}

