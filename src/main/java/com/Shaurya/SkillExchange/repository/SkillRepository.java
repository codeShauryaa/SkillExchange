package com.Shaurya.SkillExchange.repository;

import com.Shaurya.SkillExchange.model.Skill;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SkillRepository extends MongoRepository<Skill, String> {
}
