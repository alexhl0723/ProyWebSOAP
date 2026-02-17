import application.AuthService;
import infrastructure.controller.AuthController;
import infrastructure.http.HttpServer;
import infrastructure.http.Router;
import infrastructure.repository.UsuarioFileRepository;

public class Main {
    public static void main(String[] args) {

        UsuarioFileRepository usuarioRepo = new UsuarioFileRepository();
        AuthService authService = new AuthService(usuarioRepo);
        AuthController authController = new AuthController(authService);

        Router router = new Router(authController);

        HttpServer server = new HttpServer(8082, router);
        server.start();
    }
}
