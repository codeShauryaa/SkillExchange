package com.Shaurya.SkillExchange.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "Users")

public class User {
    @Id
    private String id;

    private String name;
    private String email;
    private String password;

    @DBRef
    private List<Skill> skills;  //user, admin
    @DBRef
    private List<Language> languages;

    private Set<String> roles;
}
