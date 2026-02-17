package application;

import domain.Usuario;
import infrastructure.repository.UsuarioFileRepository;
import infrastructure.security.JwtUtil;
import infrastructure.security.PasswordHasher;

import java.util.Optional;

public class AuthService {

    private final UsuarioFileRepository repo;

    public AuthService(UsuarioFileRepository repo) {
        this.repo = repo;
    }

    public String login(String email, String password) {

        Optional<Usuario> usuarioOpt = repo.findByEmail(email);

        if (usuarioOpt.isEmpty())
            return null;

        Usuario u = usuarioOpt.get();


        if (!u.getPasswordHash().equals(PasswordHasher.hash(password)))
            return null;

        return JwtUtil.generarToken(u.getEmail(), u.getRol());
    }

    public boolean register(String email, String password, String nombres) {

        if (repo.findByEmail(email).isPresent())
            return false;

        Usuario usuario = new Usuario(
                email,
                PasswordHasher.hash(password),
                nombres,
                "USER"
        );

        repo.save(usuario);
        return true;
    }
}
