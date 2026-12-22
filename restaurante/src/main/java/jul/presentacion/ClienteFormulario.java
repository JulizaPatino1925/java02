
package jul.presentacion;

import jul.dominio.Cliente;
import javax.swing.*;
import java.awt.GridLayout;

public class ClienteFormulario {

    // Atributos
    private JPanel panel;
    private JTextField txtCedula;
    private JTextField txtNombre;
    private JTextField txtTelefono;
    private JTextField txtDireccion;
    private JTextField txtEmail;

    // Constructor
    public ClienteFormulario() {

        JLabel lblCedula = new JLabel("Cedula");
        JLabel lblNombre = new JLabel("Nombre");
        JLabel lblTelefono = new JLabel("Telefono");
        JLabel lblDireccion = new JLabel("Direccion");
        JLabel lblEmail = new JLabel("Email");

        this.txtCedula = new JTextField(12);
        this.txtNombre = new JTextField(12);
        this.txtTelefono = new JTextField(12);
        this.txtDireccion = new JTextField(12);
        this.txtEmail = new JTextField(12);

        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        panel.add(lblCedula);
        panel.add(txtCedula);

        panel.add(lblNombre);
        panel.add(txtNombre);

        panel.add(lblTelefono);
        panel.add(txtTelefono);

        panel.add(lblDireccion);
        panel.add(txtDireccion);

        panel.add(lblEmail);
        panel.add(txtEmail);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }

    // Método get
    public JPanel getPanel() {
        return panel;
    }

    // Cargar datos del cliente
    public void cargarDatos(Cliente cliente) {

        this.txtCedula.setText(cliente.getCedula());
        this.txtNombre.setText(cliente.getNombre());
        this.txtTelefono.setText(cliente.getTelefono());
        this.txtDireccion.setText(cliente.getDireccion());
        this.txtEmail.setText(cliente.getEmail());
    }
}
