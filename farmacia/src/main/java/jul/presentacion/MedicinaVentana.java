package jul.presentacion;
import jul.dominio.Medicina;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MedicinaVentana {

    // Atributos
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public MedicinaVentana(String titulo, int ancho, int alto) {
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Metodo
    public void show(List<Medicina> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Medicina> lista) {

        // Creacion de la ventana
        JFrame ventana = new JFrame(titulo);

        // Configuracion de su geometria
        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Creacion de columnas
        String[] columnas = {
            "Laboratorio",
            "Id",
            "Nombre",
            "Precio",
            "Stock",
            "Vencimiento"
        };

        // Configuracion del modelo de datos
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Medicina medicina : lista) {

            Object[] fila = {
                medicina.getLaboratorio(),
                medicina.getId(),
                medicina.getNombre(),
                medicina.getPrecio(),
                medicina.getStock(),
                medicina.getFechaVencimiento()
            };

            modelo.addRow(fila);
        }

        // Agregacion de la tabla a la ventana
        JTable tabla = new JTable(modelo);
        JScrollPane panel = new JScrollPane(tabla);

        ventana.add(panel);
        ventana.setVisible(true);
    }
}                                                                                                                     