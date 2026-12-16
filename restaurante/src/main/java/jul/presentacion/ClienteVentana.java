package jul.presentacion;

import jul.dominio.Cliente;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ClienteVentana {

    // Atributos
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public ClienteVentana(String titulo, int ancho, int alto) {
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Metodo
    public void show(List<Cliente> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Cliente> lista) {

        JFrame ventana = new JFrame(titulo);

        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        String[] columnas = {
            "Cedula",
            "Nombre",
            "Telefono",
            "Direccion",
            "Email"
        };

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Cliente cliente : lista) {

            Object[] fila = {
                cliente.getCedula(),
                cliente.getNombre(),
                cliente.getTelefono(),
                cliente.getDireccion(),
                cliente.getEmail()
            };

            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);
        JScrollPane panel = new JScrollPane(tabla);

        ventana.add(panel);
        ventana.setVisible(true);
    }
}