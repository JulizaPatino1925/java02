package jul.infraestructura;

import jul.dominio.Paciente;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class PacienteRepositorioJSON {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public PacienteRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Metodos
    public List<Paciente> getAll() {

        List<Paciente> lista = new ArrayList<>();

        try {

            String contenido =
                Files.readString(Path.of(nombreArchivo));

            JsonArray datos =
                JsonParser.parseString(contenido).getAsJsonArray();

            for (JsonElement elemento : datos) {

                JsonObject fila = elemento.getAsJsonObject();

                String cedula = fila.get("cedula").getAsString();
                String nombre = fila.get("nombre").getAsString();
                String email = fila.get("email").getAsString();

                Paciente paciente =
                    new Paciente(cedula, nombre, email);

                lista.add(paciente);
            }

            return lista;

        } catch (Exception e) {

            String mensaje =
                "Error al leer archivo JSON: " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }
}