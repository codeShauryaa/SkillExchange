package com.Shaurya.SkillExchange.service;

import com.Shaurya.SkillExchange.model.Language;
import com.Shaurya.SkillExchange.model.Skill;
import com.Shaurya.SkillExchange.model.User;
import com.Shaurya.SkillExchange.repository.LanguageRepository;
import com.Shaurya.SkillExchange.repository.SkillRepository;
import com.Shaurya.SkillExchange.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final SkillRepository skillRepository;

    private final LanguageRepository languageRepository;

    public UserServiceImpl(UserRepository userRepository,
                           SkillRepository skillRepository,
                           LanguageRepository languageRepository) {
        this.userRepository = userRepository;
        this.skillRepository = skillRepository;
        this.languageRepository = languageRepository;
    }


    @Override
    public User register(User user, Skill skill, Language language) {

        Skill savedSkill = skillRepository.save(skill);
        user.setSkills(List.of(savedSkill));

        Language saveLanguage = languageRepository.save(language);
        user.setLanguages(List.of(saveLanguage));
        //  Role set
        user.setRoles(new HashSet<>());
        user.getRoles().add("USER");

        //  User save
        return userRepository.save(user);
    }


    @Override
    public String login(String email, String password) {
        return "Login successful (JWT later)";
    }

    @Override
    public User getUserById(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User updateUser(String id, User user) {
        User existing = getUserById(id);
        existing.setName(user.getName());
        return userRepository.save(existing);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }
}
