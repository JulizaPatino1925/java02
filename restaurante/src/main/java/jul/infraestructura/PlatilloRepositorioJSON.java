
package jul.infraestructura;

import jul.dominio.Platillo;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;

public class PlatilloRepositorioJSON implements PlatilloRepositorio {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public PlatilloRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Platillo> getAll() {

        try {
            Gson gson = new Gson();

            Type tipoLista = new TypeToken<List<Platillo>>(){}.getType();

            FileReader lector = new FileReader(nombreArchivo);

            List<Platillo> platillos = gson.fromJson(lector, tipoLista);

            lector.close();

            return platillos;

        } catch (Exception e) {
            System.out.println("Error al leer platillos: " + e.getMessage());
            return null;
        }
    }
          @Override
     public boolean grabar(Platillo platillo) {
    // TODO: falta programar la grabación de un platillo en el archivo json
    return true;
         }

}
