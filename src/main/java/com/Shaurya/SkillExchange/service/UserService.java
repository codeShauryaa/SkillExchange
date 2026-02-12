package com.Shaurya.SkillExchange.service;

import com.Shaurya.SkillExchange.model.Language;
import com.Shaurya.SkillExchange.model.Skill;
import com.Shaurya.SkillExchange.model.User;
import java.util.List;

public interface UserService {

    User register(User user, Skill skill, Language language);

    String login(String email, String password);

    User getUserById(String id);

    User updateUser(String id, User user);

    List<User> getAllUsers();

    void deleteUser(String id);
}
