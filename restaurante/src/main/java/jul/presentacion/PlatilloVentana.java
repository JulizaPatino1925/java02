package jul.presentacion;

import jul.dominio.Platillo;
import java.util.List;
import javax.swing.*;
import java.awt.BorderLayout;
import jul.infraestructura.PlatilloRepositorio;

public class PlatilloVentana {

    // Atributos
    private PlatilloRepositorio repo;
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public PlatilloVentana(
        PlatilloRepositorio repo,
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
    public void show(List<Platillo> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    // Dibuja la ventana y su composición
    private void dibujar(List<Platillo> lista) {

        // Creacion de la ventana
        JFrame ventana = new JFrame(titulo);

        // Configuracion de su geometria
        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Crear la platillo tabla
        PlatilloTabla tabla = new PlatilloTabla(lista);

        // Crear el formulario
        PlatilloFormulario formulario = new PlatilloFormulario();

        // Configurar el lienzo de la ventana
        JPanel panelIzquierdo = new JPanel(new BorderLayout());

        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);
        panelIzquierdo.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Agregar los objetos a la ventana
        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        // Configurar el evento de selección
        tabla.getTabla().getSelectionModel().addListSelectionListener(
            e -> {
                if (!e.getValueIsAdjusting()) {

                    Platillo platillo = tabla.getPlatilloSeleccionado();

                    if (platillo != null) {
                        formulario.cargarDatos(platillo);
                    }
                }
            }
        );

        // Configurar el boton guardar
        formulario.getBotonGrabar().addActionListener(
            e -> {
                try {
                    Platillo platillo = formulario.leerDatos();

                    boolean guardado = this.repo.grabar(platillo);

                    if (guardado) {
                        JOptionPane.showMessageDialog(
                            ventana,
                            "Platillo guardado correctamente."
                        );

                        tabla.cargarDatos(this.repo.getAll());

                    } else {
                        JOptionPane.showMessageDialog(
                            ventana,
                            "No se pudo guardar el platillo."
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
