
package jul.presentacion;

import jul.dominio.Cliente;
import java.util.List;
import javax.swing.*;
import java.awt.BorderLayout;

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

        ClienteTabla tabla = new ClienteTabla(lista);
        ClienteFormulario formulario = new ClienteFormulario();

        JPanel panelIzquierdo = new JPanel(new BorderLayout());

        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

        panelIzquierdo.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        tabla.getTabla().getSelectionModel().addListSelectionListener(
            e -> {
                if (!e.getValueIsAdjusting()) {

                    Cliente cliente = tabla.getClienteSeleccionado();

                    if (cliente != null) {
                        formulario.cargarDatos(cliente);
                    }
                }
            }
        );

        ventana.setVisible(true);
    }
}
