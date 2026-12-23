
package jul.infraestructura;

import jul.dominio.Cliente;

import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class ClienteRepositorioTXT implements ClienteRepositorio {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public ClienteRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Cliente> getAll() {

        List<Cliente> clientes = new ArrayList<>();

        try {

            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));

            for (String fila : contenido) {

                String[] datos = fila.split(";");

                Cliente cliente = new Cliente(
                    datos[0],
                    datos[1],
                    datos[2],
                    datos[3],
                    datos[4]
                );

                clientes.add(cliente);
            }

        } catch (Exception e) {
            System.out.println("Error al leer clientes: " + e.getMessage());
        }

        return clientes;
    }
         @Override
public boolean grabar(Cliente cliente) {
    // TODO: falta programar la grabación de un platillo en el archivo txt
    return true;
    }
}
