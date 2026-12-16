package jul;

import jul.dominio.Paciente;
import jul.infraestructura.PacienteRepositorioTXT;
import jul.infraestructura.PacienteRepositorioJSON;
import jul.presentacion.PacienteConsola;

import java.util.List;
import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        String nombreArchivo = args[0];

        int largoArchivo = nombreArchivo.length();
        int posicion = nombreArchivo.lastIndexOf(".");
        String tipoArchivo = nombreArchivo.substring(
            posicion + 1, largoArchivo
        ).toUpperCase();

        List<Paciente> lista = new ArrayList<>();

        switch (tipoArchivo) {

            case "TXT": {
                PacienteRepositorioTXT repo =
                    new PacienteRepositorioTXT(nombreArchivo);
                lista = repo.getAll();
                break;
            }

            case "JSON": {
                PacienteRepositorioJSON repo =
                    new PacienteRepositorioJSON(nombreArchivo);
                lista = repo.getAll();
                break;
            }

            default:
                throw new RuntimeException(
                    "El tipo de archivo no está contemplado"
                );
        }

        PacienteConsola consola = new PacienteConsola();
        consola.show(lista);
    }
}