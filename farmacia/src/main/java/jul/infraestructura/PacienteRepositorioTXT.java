package jul.infraestructura;

import jul.dominio.Paciente;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class PacienteRepositorioTXT {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public PacienteRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Metodos
    public List<Paciente> getAll() {

        List<Paciente> lista = new ArrayList<>();

        try {
            List<String> contenido =
                Files.readAllLines(Path.of(nombreArchivo));

            for (String fila : contenido) {

                String[] campos = fila.split(";");

                String cedula = campos[0];
                String nombre = campos[1];
                String email = campos[2];

                Paciente paciente =
                    new Paciente(cedula, nombre, email);

                lista.add(paciente);
            }

            return lista;

        } catch (Exception e) {

            String mensaje =
                "Error al leer archivo TXT: " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }
}