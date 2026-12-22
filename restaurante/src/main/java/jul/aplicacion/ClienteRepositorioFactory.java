
package jul.aplicacion;

import jul.dominio.Configuracion;

import jul.infraestructura.ClienteRepositorio;
import jul.infraestructura.ClienteRepositorioTXT;
import jul.infraestructura.ClienteRepositorioJSON;
import jul.infraestructura.ClienteRepositorioDB;

public class ClienteRepositorioFactory {

    public static ClienteRepositorio get(Configuracion config) {

        String tipo = config.getTipoArchivo();
        String archivo = config.getArchivoClientes();

        switch (tipo) {

            case "TXT" -> {
                return new ClienteRepositorioTXT(archivo);
            }

            case "JSON" -> {
                return new ClienteRepositorioJSON(archivo);
            }

            case "DB" -> {
                return new ClienteRepositorioDB(config);
            }

            default -> {
                throw new RuntimeException(
                    "El tipo de archivo no está contemplado"
                );
            }
        }
    }
}
