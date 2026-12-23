package jul.presentacion;

import jul.dominio.Cliente;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;

public class ClienteTabla {

    // Atributos
    private JScrollPane panel;
    private JTable tabla;
    private List<Cliente> lista;

    // Constructor
    public ClienteTabla(List<Cliente> lista) {

        this.lista = lista;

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

        this.tabla = new JTable(modelo);
        this.panel = new JScrollPane(tabla);
    }

    // Métodos get
    public JScrollPane getPanel() {
        return panel;
    }

    public JTable getTabla() {
        return tabla;
    }

    // Obtener cliente seleccionado
    public Cliente getClienteSeleccionado() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            return null;
        }

        int indice = tabla.convertRowIndexToModel(fila);

        return lista.get(indice);
    }
	// Actualizar los datos de la tabla
public void cargarDatos(List<Cliente> lista) {

    this.lista = lista;

    DefaultTableModel modelo =
        (DefaultTableModel) tabla.getModel();

    modelo.setRowCount(0);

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
}

}