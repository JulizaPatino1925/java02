
package jul.infraestructura;

import jul.dominio.Platillo;

import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlatilloRepositorioTXT implements PlatilloRepositorio {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public PlatilloRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Platillo> getAll() {

        List<Platillo> platillos = new ArrayList<>();

        try {
            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));

            for (String fila : contenido) {

                String[] datos = fila.split(";");

                Platillo platillo = new Platillo(
                    datos[0],
                    datos[1],
                    datos[2],
                    Double.parseDouble(datos[3]),
                    Boolean.parseBoolean(datos[4])
                );

                platillos.add(platillo);
            }

        } catch (Exception e) {
            System.out.println("Error al leer platillos: " + e.getMessage());
        }

        return platillos;
    }
          @Override
     public boolean grabar(Platillo platillo) {
    // TODO: falta programar la grabación de un platillo en el archivo txt
    return true;
}

}
