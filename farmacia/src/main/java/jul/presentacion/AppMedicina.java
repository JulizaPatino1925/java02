package jul;

import jul.dominio.Medicina;
import jul.infraestructura.MedicinaRepositorioTXT;
import jul.infraestructura.MedicinaRepositorioJSON;
import jul.presentacion.MedicinaVentana;

import java.util.List;
import java.util.ArrayList;

public class AppMedicina {

    public static void main(String[] args) {

        String nombreArchivo = args[0];

        int largoArchivo = nombreArchivo.length();
        int posicion = nombreArchivo.lastIndexOf(".");

        String tipoArchivo = nombreArchivo.substring(
            posicion + 1, largoArchivo
        ).toUpperCase();

        List<Medicina> lista = new ArrayList<>();

        switch (tipoArchivo) {

            case "TXT": {
                MedicinaRepositorioTXT repo =
                    new MedicinaRepositorioTXT(nombreArchivo);
                lista = repo.getAll();
                break;
            }

            case "JSON": {
                MedicinaRepositorioJSON repo =
                    new MedicinaRepositorioJSON(nombreArchivo);
                lista = repo.getAll();
                break;
            }

            default:
                throw new RuntimeException(
                    "El tipo de archivo no está contemplado"
                );
        }

        MedicinaVentana ventana = new MedicinaVentana("Tabla de Medicina", 800 , 600);
        ventana.show(lista);
    }
}