package jul.infraestructura;

import jul.dominio.Platillo;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;

public class PlatilloRepositorioJSON {

    public List<Platillo> obtenerPlatillos(String nombreArchivo) {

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
}