 
package jul.infraestructura;

import jul.dominio.Medicina;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class MedicinaRepositorioTXT implements MedicinaRepositorio {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public MedicinaRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Metodos
    @Override
    public List<Medicina> getAll() {

        List<Medicina> lista = new ArrayList<>();

        try {

            List<String> contenido =
                Files.readAllLines(Path.of(nombreArchivo));

            for (String fila : contenido) {

                String[] campos = fila.split(";");

                String laboratorio = campos[0];
                String id = campos[1];
                String nombre = campos[2];
                String precio = campos[3];
                String stock = campos[4];
                String fechavencimiento = campos[5];

                Medicina medicina = new Medicina(
                    laboratorio,
                    id,
                    nombre,
                    precio,
                    stock,
                    fechavencimiento
                );

                lista.add(medicina);
            }

            return lista;

        } catch (Exception e) {

            String mensaje =
                "Error al leer archivo TXT: " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }
}

