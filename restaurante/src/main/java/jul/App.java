
package jul;

import jul.dominio.Platillo;
import jul.dominio.Configuracion;
import java.util.List;
import jul.infraestructura.PlatilloRepositorio;
import jul.aplicacion.PlatilloRepositorioFactory;
import jul.presentacion.PlatilloVentana;

public class App {

    public static void main(String[] args) {

        // Crear configuración
        Configuracion config = new Configuracion();

        // Crear repositorio
        PlatilloRepositorio repo = PlatilloRepositorioFactory.get(config);

        // Obtener lista de platillos
        List<Platillo> lista = repo.getAll();

        // Mostrar ventana
        PlatilloVentana ventana = new PlatilloVentana(
            "Tabla de Platillos", 800, 600
        );

        ventana.show(lista);
    }
}
