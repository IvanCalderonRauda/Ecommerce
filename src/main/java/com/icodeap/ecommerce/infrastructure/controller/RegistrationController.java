package com.icodeap.ecommerce.infrastructure.controller;

import com.icodeap.ecommerce.application.service.RegistrationService;
import com.icodeap.ecommerce.domain.User;
import com.icodeap.ecommerce.infrastructure.dto.UserDTO;
import com.icodeap.ecommerce.infrastructure.mapper.UserMapper;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    private final RegistrationService registrationService;
    private final UserMapper userMapper;

    public RegistrationController(RegistrationService registrationService, UserMapper userMapper) {
        this.registrationService = registrationService;
        this.userMapper = userMapper;
    }

    @GetMapping
    public String showRegister(Model model) {
        model.addAttribute("userDTO", new UserDTO());
        return "register";
    }

    @PostMapping
    public String createUser(@Valid UserDTO userDTO, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            bindingResult.getFieldErrors().forEach(error ->
                    System.out.println(error.getField() + ": " + error.getDefaultMessage()));
            model.addAttribute("userDTO", userDTO);
            return "register";
        }
        User user = userMapper.toUser(userDTO);
        registrationService.createUser(user);
        model.addAttribute("mensaje", "Usuario registrado correctamente");
        return "register";
    }
}
