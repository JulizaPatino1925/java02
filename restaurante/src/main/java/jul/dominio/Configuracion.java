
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
    private String archivoClientes;
    private String archivoPlatillos;
    private String tipoArchivo;
    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    // Constructor
    public Configuracion() {
        try {
            String contenido = Files.readString(Path.of(ARCHIVO_CONFIG));

            JsonElement elemento = JsonParser.parseString(contenido);
            JsonObject fila = elemento.getAsJsonObject();

            this.archivoClientes = fila.get("archivoClientes").getAsString();
            this.archivoPlatillos = fila.get("archivoPlatillos").getAsString();
            this.tipoArchivo = fila.get("tipoArchivo").getAsString();

            this.DBUrl = fila.get("DBUrl").getAsString();
            this.DBUser = fila.get("DBUser").getAsString();
            this.DBPassword = fila.get("DBPassword").getAsString();

        } catch (Exception e) {
            throw new RuntimeException(
                "Error al leer configuración: " + e.getMessage(), e
            );
        }
    }

    // Métodos GET
    public String getArchivoClientes() {
        return archivoClientes;
    }

    public String getArchivoPlatillos() {
        return archivoPlatillos;
    }

    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public String getDBUrl() {
        return DBUrl;
    }

    public String getDBUser() {
        return DBUser;
    }

    public String getDBPass() {
        return DBPassword;
    }
}

