package jul.presentacion;

import jul.dominio.Cliente;
import java.util.List;
import javax.swing.*;
import java.awt.BorderLayout;
import jul.infraestructura.ClienteRepositorio;

public class ClienteVentana {

    // Atributos
    private String titulo;
    private int ancho;
    private int alto;
    private ClienteRepositorio repo;

    // Constructor
    public ClienteVentana(
        ClienteRepositorio repo,
        String titulo,
        int ancho,
        int alto
    ) {
        this.repo = repo;
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Metodo
    public void show(List<Cliente> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    // Dibuja la ventana y su composición
    private void dibujar(List<Cliente> lista) {

        // Creacion de la ventana
        JFrame ventana = new JFrame(titulo);

        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Crear la tabla
        ClienteTabla tabla = new ClienteTabla(lista);

        // Crear el formulario
        ClienteFormulario formulario = new ClienteFormulario();

        // Configurar el panel izquierdo
        JPanel panelIzquierdo = new JPanel(new BorderLayout());

        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

        panelIzquierdo.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Agregar los objetos a la ventana
        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        // Configurar el evento de seleccion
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

        // Configurar el boton guardar
        formulario.getBotonGrabar().addActionListener(
            e -> {
                try {
                    Cliente cliente = formulario.leerDatos();

                    boolean guardado = this.repo.grabar(cliente);

                    if (guardado) {
                        JOptionPane.showMessageDialog(
                            ventana,
                            "Cliente guardado correctamente."
                        );

                        // Actualizar la tabla
                        tabla.cargarDatos(this.repo.getAll());

                    } else {
                        JOptionPane.showMessageDialog(
                            ventana,
                            "No se pudo guardar el cliente."
                        );
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                        ventana,
                        "Error al guardar: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        );

        // Mostrar ventana
        ventana.setVisible(true);
    }
}
