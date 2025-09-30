package com.primerproyecto.primerproyecto.services;

import com.primerproyecto.primerproyecto.entity.Usuario;
import com.primerproyecto.primerproyecto.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    System.out.println("Buscando usuario: " + username);
    Usuario usuario = usuarioRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
    System.out.println("Usuario cargado: " + usuario.getUsername() + ", rol: " + usuario.getRol());

    return org.springframework.security.core.userdetails.User.withUsername(usuario.getUsername())
            .password(usuario.getPassword())
            .roles(usuario.getRol())
            .build();
}

}