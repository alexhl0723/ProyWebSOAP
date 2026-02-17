package infrastructure.http;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class HttpServer {

    private final int port;
    private final Router router;

    public HttpServer(int port, Router router) {
        this.port = port;
        this.router = router;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("🚀 Servidor iniciado en puerto " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                new Thread(() -> handleClient(socket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleClient(Socket socket) {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()))
        ) {

            // Leer la primera línea del request
            String requestLine = in.readLine();
            if (requestLine == null) return;

            String[] parts = requestLine.split(" ");
            String method = parts[0];
            String path = parts[1];

            // Leer el resto del request (headers + body)
            StringBuilder bodyBuilder = new StringBuilder();
            String line;
            int contentLength = 0;

            while (!(line = in.readLine()).isEmpty()) {
                if (line.startsWith("Content-Length:")) {
                    contentLength = Integer.parseInt(line.split(":")[1].trim());
                }
            }

            // Leer el body
            if (contentLength > 0) {
                for (int i = 0; i < contentLength; i++) {
                    bodyBuilder.append((char) in.read());
                }
            }

            String body = bodyBuilder.toString();

            // Procesar en el router
            String response = router.handle(method, path, body);

            out.write(response);
            out.flush();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
