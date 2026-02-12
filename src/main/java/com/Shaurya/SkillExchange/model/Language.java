package com.Shaurya.SkillExchange.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Collection;

@Data
@Document(collection = "language")
public class Language {

    @Id
    private String id;

    private String language;
    private String level;
}
