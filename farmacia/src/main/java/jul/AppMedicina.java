
package jul;
import jul.dominio.Medicina;
import jul.dominio.Configuracion;
import java.util.List;
import jul.infraestructura.MedicinaRepositorio;
import jul.aplicacion.MedicinaRepositorioFactory;
import jul.presentacion.MedicinaVentana;



public class AppMedicina {

    public static void main(String[] args) {

        // Crear configuración
       Configuracion config = new Configuracion();

      MedicinaRepositorio repo = MedicinaRepositorioFactory.get(config.getTipoArchivo(),config.getNombreArchivo());
        // Obtener lista de medicinas
        List<Medicina> lista = repo.getAll();
       
        // Mostrar ventana
        MedicinaVentana ventana =
            new MedicinaVentana("Tabla de Medicina", 800, 600);

        ventana.show(lista);
    }
}
