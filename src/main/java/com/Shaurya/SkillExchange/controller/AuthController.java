package com.Shaurya.SkillExchange.controller;

import com.Shaurya.SkillExchange.dto.RegisterRequest;
import com.Shaurya.SkillExchange.dto.LoginRequest;
import com.Shaurya.SkillExchange.dto.RegisterResponse;
import com.Shaurya.SkillExchange.model.Language;
import com.Shaurya.SkillExchange.model.Skill;
import com.Shaurya.SkillExchange.model.User;
import com.Shaurya.SkillExchange.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/testing")
    public String test(){
        return "its running";
    }

    // ================= REGISTER =================
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @RequestBody RegisterRequest request
    ) {

        Skill skill = new Skill();
        skill.setSkill(request.getSkill());
        Language language = new Language();
        language.setLanguage(request.getLanguage());
        language.setLevel(request.getLevel());
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());


        User savedUser = userService.register(user, skill, language);

        RegisterResponse response = new RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getSkills(),
                savedUser.getLanguages()
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody LoginRequest request
    ) {

        String message = userService.login(
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity.ok(message);
    }

    // ================= GET PROFILE =================
    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUserById(
            @PathVariable String id
    ) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    // ================= UPDATE PROFILE =================
    @PutMapping("/user/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable String id,
            @RequestBody User user
    ) {
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    // ================= ADMIN: GET ALL USERS =================
    @GetMapping("/admin/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    // ================= ADMIN: DELETE USER =================
    @DeleteMapping("/admin/user/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable String id
    ) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }
}

