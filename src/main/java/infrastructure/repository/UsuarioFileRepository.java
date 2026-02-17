package infrastructure.repository;

import domain.Usuario;
import java.io.*;
import java.util.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class UsuarioFileRepository {

    private final File file = new File("src/infrastructure/storage/usuarios.json");

    public UsuarioFileRepository() {
        try {
            File folder = new File("src/infrastructure/storage/");
            if (!folder.exists()) {
                folder.mkdirs(); // CREA LOS DIRECTORIOS
            }

            if (!file.exists()) {
                file.createNewFile();
                writeJson(new JSONArray());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private JSONArray readJson() throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String text = br.readLine();
            return text == null ? new JSONArray() : new JSONArray(text);
        }
    }

    private void writeJson(JSONArray array) throws Exception {
        try (FileWriter fw = new FileWriter(file)) {
            fw.write(array.toString());
        }
    }

    public Optional<Usuario> findByEmail(String email) {
        try {
            JSONArray array = readJson();
            for (int i = 0; i < array.length(); i++) {
                JSONObject o = array.getJSONObject(i);
                if (o.getString("email").equals(email)) {
                    return Optional.of(
                            new Usuario(
                                    o.getString("email"),
                                    o.getString("passwordHash"),
                                    o.getString("nombres"),
                                    o.getString("rol")
                            )
                    );
                }
            }
        } catch (Exception e) { e.printStackTrace(); }

        return Optional.empty();
    }

    public void save(Usuario usuario) {
        try {
            JSONArray array = readJson();

            JSONObject o = new JSONObject();
            o.put("email", usuario.getEmail());
            o.put("passwordHash", usuario.getPasswordHash());
            o.put("nombres", usuario.getNombres());
            o.put("rol", usuario.getRol());

            array.put(o);

            writeJson(array);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
