package infrastructure.security;

import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class JwtUtil {

    private static final String SECRET = "MI_SECRETO_SUPER_SEGURO";

    public static String generarToken(String email, String rol) {
        try {
            String header = Base64.getUrlEncoder().encodeToString("{\"alg\":\"HS256\"}".getBytes());

            String payload = Base64.getUrlEncoder().encodeToString(
                    ("{\"email\":\"" + email + "\",\"rol\":\"" + rol + "\"}").getBytes()
            );

            String firma = hmacSha256(header + "." + payload, SECRET);

            return header + "." + payload + "." + firma;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static String hmacSha256(String data, String secret) throws Exception {
        Mac sha256 = Mac.getInstance("HmacSHA256");
        sha256.init(new SecretKeySpec(secret.getBytes(), "HmacSHA256"));
        return Base64.getUrlEncoder().encodeToString(sha256.doFinal(data.getBytes()));
    }
}
