
package jul.presentacion;

import jul.dominio.Platillo;
import javax.swing.*;
import java.awt.GridLayout;

public class PlatilloFormulario {

    // Atributos
    private JPanel panel;
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtDescripcion;
    private JTextField txtPrecio;
    private JTextField txtDisponible;
    private JButton btnGrabar;

    // Constructor
    public PlatilloFormulario() {

        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        // Crear campos
        this.txtId = new JTextField(12);
        this.txtNombre = new JTextField(12);
        this.txtDescripcion = new JTextField(12);
        this.txtPrecio = new JTextField(12);
        this.txtDisponible = new JTextField(12);

        // Agregar etiquetas y campos
        this.panel.add(new JLabel("ID:"));
        this.panel.add(this.txtId);

        this.panel.add(new JLabel("Nombre:"));
        this.panel.add(this.txtNombre);

        this.panel.add(new JLabel("Descripcion:"));
        this.panel.add(this.txtDescripcion);

        this.panel.add(new JLabel("Precio:"));
        this.panel.add(this.txtPrecio);

        this.panel.add(new JLabel("Disponible:"));
        this.panel.add(this.txtDisponible);

        // Botones
       this.btnGrabar = new JButton("Grabar");
       JButton btnBorrar = new JButton("Borrar");

this.panel.add(this.btnGrabar);
this.panel.add(btnBorrar);
    }

    // Metodo get
    public JPanel getPanel() {return this.panel;}
  public JButton getBotonGrabar() {return this.btnGrabar;}

    // Cargar datos del platillo
    public void cargarDatos(Platillo platillo) {

        this.txtId.setText(platillo.getIdPlatillo());
        this.txtNombre.setText(platillo.getNombre());
        this.txtDescripcion.setText(platillo.getDescripcion());
        this.txtPrecio.setText(String.valueOf(platillo.getPrecio()));
        this.txtDisponible.setText(String.valueOf(platillo.getDisponible()));
    }
    // Leer los datos del formulario
     public Platillo leerDatos() {

    Platillo platillo = new Platillo(
        this.txtId.getText(),
        this.txtNombre.getText(),
        this.txtDescripcion.getText(),
        Double.parseDouble(this.txtPrecio.getText()),
        Boolean.parseBoolean(this.txtDisponible.getText())
    );

    return platillo;
   }
}

