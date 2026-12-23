package jul.infraestructura;

import jul.dominio.Cliente;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;

public class ClienteRepositorioJSON implements ClienteRepositorio {

  // Atributos
    private String nombreArchivo;

    // Constructor
    public ClienteRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Cliente> getAll() {
     
    

        try {

            Gson gson = new Gson();

            Type tipoLista = new TypeToken<List<Cliente>>(){}.getType();

            FileReader lector = new FileReader(nombreArchivo);

            List<Cliente> clientes = gson.fromJson(lector, tipoLista);

            lector.close();

            return clientes;

        } catch (Exception e) {

            System.out.println("Error al leer clientes: " + e.getMessage());

            return null;
        }
    }

       public boolean grabar(Cliente cliente) {
    // TODO: falta programar la grabación de un platillo en el archivo json
    return true;
     }
}