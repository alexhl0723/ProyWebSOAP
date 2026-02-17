package infrastructure.controller;

import application.AuthService;
import infrastructure.http.HttpResponses;
import org.json.JSONObject;

public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    public String login(String body) {
        JSONObject json = new JSONObject(body);

        String email = json.getString("email");
        String password = json.getString("password");

        String token = authService.login(email, password);

        if (token == null)
            return HttpResponses.unauthorized("Credenciales incorrectas");

        return HttpResponses.ok("{\"token\":\"" + token + "\"}");
    }

    public String register(String body) {
        JSONObject json = new JSONObject(body);

        String email = json.getString("email");
        String password = json.getString("password");
        String nombres = json.getString("nombres");

        boolean ok = authService.register(email, password, nombres);

        if (!ok)
            return HttpResponses.badRequest("El correo ya existe");

        return HttpResponses.ok("{\"message\":\"Usuario registrado\"}");
    }
}
