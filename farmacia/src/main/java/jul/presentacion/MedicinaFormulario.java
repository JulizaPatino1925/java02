

package jul.presentacion;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;
import jul.dominio.Medicina;

public class MedicinaFormulario {

    // Atributos
    private JPanel panel;
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextField txtStock;
    private JTextField txtLaboratorio;
    private JTextField txtFechaVencimiento;

    // Constructor
    public MedicinaFormulario() {

        // Creamos el par etiqueta por cada atributo
        JLabel lblId = new JLabel("Id");
        JLabel lblNombre = new JLabel("Medicina");
        JLabel lblPrecio = new JLabel("Precio");
        JLabel lblStock = new JLabel("Stock");
        JLabel lblLaboratorio = new JLabel("Laboratorio");
        JLabel lblFechaVencimiento = new JLabel("Vencimiento");

        // Creamos los campos de texto
        this.txtId = new JTextField(12);
        this.txtNombre = new JTextField(12);
        this.txtPrecio = new JTextField(12);
        this.txtStock = new JTextField(12);
        this.txtLaboratorio = new JTextField(12);
        this.txtFechaVencimiento = new JTextField(12);

        // Crear botones para el formulario
        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        // Crear y configurar el panel
        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        // Agregar campos y botones al panel
        panel.add(lblId);
        panel.add(txtId);

        panel.add(lblNombre);
        panel.add(txtNombre);

        panel.add(lblPrecio);
        panel.add(txtPrecio);

        panel.add(lblStock);
        panel.add(txtStock);

        panel.add(lblLaboratorio);
        panel.add(txtLaboratorio);

        panel.add(lblFechaVencimiento);
        panel.add(txtFechaVencimiento);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }

    // Metodo para obtener el panel
    public JPanel getPanel() {
        return panel;
    }

    // Metodo para cargar datos
    public void cargarDatos(Medicina medicina) {

        this.txtId.setText(medicina.getId());
        this.txtNombre.setText(medicina.getNombre());
        this.txtPrecio.setText(String.valueOf(medicina.getPrecio()));
        this.txtStock.setText(String.valueOf(medicina.getStock()));
        this.txtLaboratorio.setText(medicina.getLaboratorio());
        this.txtFechaVencimiento.setText(
            String.valueOf(medicina.getFechaVencimiento())
        );
    }
}
