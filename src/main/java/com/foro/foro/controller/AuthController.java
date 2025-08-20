package com.foro.foro.controller;
import com.foro.foro.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        // ⚠️ Aquí deberías validar contra base de datos de usuarios.
        // Para el reto, asumimos que cualquier user/pass es válido.
        return JwtUtil.generateToken(username);
    }
}
