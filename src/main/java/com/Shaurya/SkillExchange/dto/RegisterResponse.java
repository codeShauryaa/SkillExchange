package com.Shaurya.SkillExchange.dto;


import com.Shaurya.SkillExchange.model.Language;
import com.Shaurya.SkillExchange.model.Skill;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class RegisterResponse {

    private String id;
    private String name;
    private String email;
    private List<Skill> skills;
    private List<Language> languages;
}

