package infrastructure.http;

public class HttpResponses {

    public static String ok(String json) {
        return "HTTP/1.1 200 OK\r\n" +
                "Content-Type: application/json\r\n" +
                "Content-Length: " + json.length() + "\r\n\r\n" +
                json;
    }

    public static String badRequest(String msg) {
        String json = "{\"error\":\"" + msg + "\"}";
        return "HTTP/1.1 400 Bad Request\r\n" +
                "Content-Type: application/json\r\n" +
                "Content-Length: " + json.length() + "\r\n\r\n" +
                json;
    }

    public static String notFound() {
        String json = "{\"error\":\"No encontrado\"}";
        return "HTTP/1.1 404 Not Found\r\n" +
                "Content-Type: application/json\r\n" +
                "Content-Length: " + json.length() + "\r\n\r\n" +
                json;
    }

    public static String unauthorized(String msg) {
        String json = "{\"error\":\"" + msg + "\"}";
        return "HTTP/1.1 401 Unauthorized\r\n" +
                "Content-Type: application/json\r\n" +
                "Content-Length: " + json.length() + "\r\n\r\n" +
                json;
    }
}
