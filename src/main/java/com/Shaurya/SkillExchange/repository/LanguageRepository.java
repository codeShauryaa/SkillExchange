package com.Shaurya.SkillExchange.repository;

import com.Shaurya.SkillExchange.model.Language;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LanguageRepository extends MongoRepository<Language, String> {
}
