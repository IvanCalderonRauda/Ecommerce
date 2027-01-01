package com.icodeap.ecommerce.infrastructure.controller;

import com.icodeap.ecommerce.application.service.LoginService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/login")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping
    public String showLogin() {
        return "login";
    }

    @PostMapping
    public String login(@RequestParam String username, @RequestParam String password,
                        HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        if (loginService.access(username, password, session)) {
            redirectAttributes.addFlashAttribute("iduser", session.getAttribute("iduser"));
            return "redirect:/home";
        }
        model.addAttribute("error", "Usuario o contraseña incorrectos");
        return "login";
    }
}
