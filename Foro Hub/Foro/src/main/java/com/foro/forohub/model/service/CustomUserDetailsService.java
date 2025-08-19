package com.foro.forohub.model.service;

import com.foro.forohub.model.domain.Usuario;
import com.foro.forohub.model.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByCorreo(correo) // 👈 busca por tu campo real en la BD
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + correo));

        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getCorreo())
                .password(usuario.getPassword())    //  debe estar encriptado con BCrypt
                .authorities("USER") // obligatorio poner al menos 1 autoridad
                .build();
    }
}
