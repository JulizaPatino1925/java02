package jul.dominio;

public class Paciente {

    // Atributos
    private String cedula;
    private String nombre;
    private String email;

    // Constructor
    public Paciente(String cedula, String nombre, String email) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.email = email;
    }

    // Metodos get
    public String getCedula() {
        return this.cedula;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getEmail() {
        return this.email;
    }
}