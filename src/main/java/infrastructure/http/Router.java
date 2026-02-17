package infrastructure.http;

import infrastructure.controller.AuthController;

public class Router {

    private final AuthController authController;

    public Router(AuthController authController) {
        this.authController = authController;
    }

    public String handle(String method, String path, String body) {

        // LOGIN
        if (method.equals("POST") && path.equals("/auth/login")) {
            return authController.login(body);
        }

        // REGISTER
        if (method.equals("POST") && path.equals("/auth/register")) {
            return authController.register(body);
        }


        return HttpResponses.notFound();
    }
}
