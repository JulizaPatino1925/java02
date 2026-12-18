package jul.dominio;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Medicina {
//Atributos
    private String laboratorio;
    private String id;
    private String nombre;
    private BigDecimal precio;
    private int stock;
    private LocalDate fechaVencimiento;

    // Constructores
    public Medicina(
        String laboratorio,
        String id,
        String nombre,
        String precio,
        String stock,
        String fechaVencimiento
    ) {
        this.laboratorio = laboratorio;
        this.id = id;
        this.nombre = nombre;

        BigDecimal precioBD = new BigDecimal(precio);
        this.precio = precioBD;

        int stockINT = Integer.parseInt(stock);
        this.stock = stockINT;

        LocalDate fechaLD = LocalDate.parse(fechaVencimiento);
        this.fechaVencimiento = fechaLD;
    }

    // Metodos
    public String getLaboratorio() {
        return laboratorio;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }
}

