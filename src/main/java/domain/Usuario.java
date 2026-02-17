package domain;

public class Usuario {
    private String email;
    private String passwordHash;
    private String nombres;
    private String rol;

    public Usuario(String email, String passwordHash, String nombres, String rol) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.nombres = nombres;
        this.rol = rol;
    }

    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public String getNombres() { return nombres; }
    public String getRol() { return rol; }
}
