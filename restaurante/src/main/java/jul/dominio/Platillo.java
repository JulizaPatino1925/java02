package jul.dominio;
public class Platillo {

    // Atributos
    private String idPlatillo;
    private String nombre;
    private String descripcion;
    private double precio;
    private boolean disponible;
     // Constructor
    public Platillo(String idPlatillo, String nombre, String descripcion,double precio, boolean disponible) {
        this.idPlatillo = idPlatillo;
        this.nombre = nombre;
        this.descripcion = descripcion;
    	this.precio = precio;
	this.disponible = disponible;
      }
    // Metodos get
    public String getIdPlatillo() {
        return this.idPlatillo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getPrecio() {
        return this.precio;
    }
     public String getDescripcion() {
        return this.descripcion;
    }
     public boolean getDisponible() {
        return this.disponible;
    }
}