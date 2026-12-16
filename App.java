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
	 int largoArchivo = nombreArchivo.lengh();
	 int posicion = nombreArchivo.lastIndexOf(".");
	 String TipoArchivo = nombreArchivo.substring(posicion+1,largoArchivo).UpperCase();
	 String tipoArchivo = nombreArchivo
         List<Paciente> lista = new ArrayList <>();
	switch(TipoArchivo){
          case "TXT" → {
	    PacienteRepositorioTXT repo = new PacienteRepositorioTXT(nombreArchivo);
	    lista = repo.getAll();
     	   }
	case "JSON" → {
	   PacienteRepositorioJSON repo = new PacienteRepositorioJSON(nombreArchivo);
	    lista = repo.getAll();
     	   }
	default → 
	throw new RuntimeException ("El tipo de archivo no esta contemplado");
          }
      
        }
	PacienteConsola consola = new  PacienteConsola ();
        consola.show(lista);
     }
  }