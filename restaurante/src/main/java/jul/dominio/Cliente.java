package jul.dominio;

public class Cliente {

    // Atributos
   private String cedula;
   private String nombre;
   private String telefono;
   private String direccion;
   private String email;
    // Constructor
    public Cliente(String cedula, String nombre, String telefono ,String direccion , String email) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
    	this.direccion = direccion;
	this.email = email;

	}
    // Metodos get
    public String getCedula() {
        return this.cedula;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getTelefono() {
        return this.telefono;
    }
 public String getDireccion() {
        return this.direccion;
    }

    public String getEmail() {
        return this.email;
    }
}