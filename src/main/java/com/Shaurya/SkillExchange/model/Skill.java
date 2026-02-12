package com.Shaurya.SkillExchange.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "skill")
@Data
public class Skill {

    @Id
    private String id;

    private String skill;
}
