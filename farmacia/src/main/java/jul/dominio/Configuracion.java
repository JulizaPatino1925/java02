
package jul.dominio;

import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;

public class Configuracion {

    // Constantes
    private static final String ARCHIVO_CONFIG = "config.json";

    // Atributos
    private String nombreArchivo;
    private String tipoArchivo;
    private String tipoSalida;
    private String plantillaHTML;

    // Constructor
    public Configuracion() {
        try {
            String contenido = Files.readString(Path.of(ARCHIVO_CONFIG));

            JsonElement elemento = JsonParser.parseString(contenido);
            JsonObject fila = elemento.getAsJsonObject();

            this.nombreArchivo = fila.get("nombreArchivo").getAsString();
            this.tipoArchivo = fila.get("tipoArchivo").getAsString();
            this.tipoSalida = fila.get("tipoSalida").getAsString();
            this.plantillaHTML = fila.get("plantillaHTML").getAsString();

        } catch (Exception e) {
            throw new RuntimeException(
                "Error al leer configuración: " + e.getMessage(), e
            );
        }
    }

    // Métodos
    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public String getTipoSalida() {
        return tipoSalida;
    }

    public String getPlantillaHTML() {
        return plantillaHTML;
    }
}



