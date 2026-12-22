
package jul.aplicacion;

import jul.dominio.Configuracion;

import jul.infraestructura.PlatilloRepositorio;
import jul.infraestructura.PlatilloRepositorioTXT;
import jul.infraestructura.PlatilloRepositorioJSON;
import jul.infraestructura.PlatilloRepositorioDB;

public class PlatilloRepositorioFactory {

    public static PlatilloRepositorio get(Configuracion config) {

        String tipo = config.getTipoArchivo();
        String archivo = config.getArchivoPlatillos();

        switch (tipo) {

            case "TXT":
                return new PlatilloRepositorioTXT(archivo);

            case "JSON":
                return new PlatilloRepositorioJSON(archivo);

            case "DB":
                return new PlatilloRepositorioDB(config);

            default:
                throw new RuntimeException(
                    "El tipo de archivo no está contemplado"
                );
        }
    }
}

