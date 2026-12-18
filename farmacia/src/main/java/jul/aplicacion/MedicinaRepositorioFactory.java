
package jul.aplicacion;

import jul.infraestructura.MedicinaRepositorioTXT;
import jul.infraestructura.MedicinaRepositorioJSON;
import jul.infraestructura.MedicinaRepositorio;

public class MedicinaRepositorioFactory {

    public static MedicinaRepositorio get(String tipo, String archivo) {

        switch (tipo) {

            case "TXT" -> {
                return new MedicinaRepositorioTXT(archivo);
            }

            case "JSON" -> {
                return new MedicinaRepositorioJSON(archivo);
            }

            default -> {
                throw new RuntimeException(
                    "El tipo de archivo no está contemplado"
                );
            }
        }
    }
}
