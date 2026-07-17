package com.grupo06.backend_dulce_alegria.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grupo06.backend_dulce_alegria.model.entity.Cliente;
import com.grupo06.backend_dulce_alegria.model.entity.Users_admin;
import com.grupo06.backend_dulce_alegria.model.repository.ClienteRepository;
import com.grupo06.backend_dulce_alegria.model.repository.Users_adminRepository;
import com.grupo06.backend_dulce_alegria.security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    private final Users_adminRepository users_adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final ClienteRepository clienteRepository;
    private JwtUtil jwtUtil;

    public AuthController(Users_adminRepository users_adminRepository, PasswordEncoder passwordEncoder,
            ClienteRepository clienteRepository, JwtUtil jwtUtil) { 
        this.users_adminRepository = users_adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.clienteRepository = clienteRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request){
        String correo = request.get("correo");
        String contrasena = request.get("contrasena");


        Optional<Users_admin> adminOpt = users_adminRepository.findByCorreo(correo);

        if(adminOpt.isPresent() && passwordEncoder.matches(contrasena, adminOpt.get().getContrasena())){
            Users_admin users_admin = adminOpt.get();
            // Generamos el token con los roles del admin
            String token = jwtUtil.generateToken(users_admin.getCorreo(), users_admin.getRoles().stream().toList());
            return ResponseEntity.ok(Map.of(
                "token", token ,
                "roles", users_admin.getRoles()));
        }

        Optional<Cliente> clienteOpt = clienteRepository.findByCorreo(correo);

        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();

            if (passwordEncoder.matches(contrasena, cliente.getContrasena())) {


                List<String> rolesCliente = List.of("USER");
                String token = jwtUtil.generateToken(cliente.getCorreo(), rolesCliente);
                
                return ResponseEntity.ok(Map.of(
                    "token", token, 
                    "roles", rolesCliente,
                    "nombre", cliente.getNombre_completo() ,
                    "direccion", cliente.getDireccion(),
                    "telefono",cliente.getTelefono()
                ));
            }
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("mensaje", "Usuario o Contraseña incorrectos"));
    }
}