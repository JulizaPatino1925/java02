package jul.presentacion;

import jul.dominio.Platillo;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PlatilloVentana {

    // Atributos
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public PlatilloVentana(String titulo, int ancho, int alto) {
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Metodo
    public void show(List<Platillo> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Platillo> lista) {

        // Creacion de la ventana
        JFrame ventana = new JFrame(titulo);

        // Configuracion de su geometria
        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Creacion de columnas
        String[] columnas = {
            "Codigo",
            "Nombre",
            "Descripcion",
            "Precio",
            "Disponible"
        };

        // Configuracion del modelo de datos
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Platillo platillo : lista) {

            Object[] fila = {
                platillo.getIdPlatillo(),
                platillo.getNombre(),
                platillo.getDescripcion(),
                platillo.getPrecio(),
                platillo.getDisponible()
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