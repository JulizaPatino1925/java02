
package jul.presentacion;

import jul.dominio.Platillo;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;

public class PlatilloTabla {

    // Atributos
    private JScrollPane panel;
    private JTable tabla;
    private List<Platillo> lista;

    // Constructor
    public PlatilloTabla(List<Platillo> lista) {
        this.lista = lista;

        String[] columnas = {
            "ID",
            "Nombre",
            "Descripcion",
            "Precio",
            "Disponible"
        };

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

        this.tabla = new JTable(modelo);
        this.panel = new JScrollPane(this.tabla);
    }

    // Metodo get
    public JScrollPane getPanel() {
        return this.panel;
    }

    public JTable getTabla() {
        return this.tabla;
    }

    // Obtener platillo seleccionado
    public Platillo getPlatilloSeleccionado() {

        int fila = this.tabla.getSelectedRow();

        if (fila == -1) {
            return null;
        }

        int indice = this.tabla.convertRowIndexToModel(fila);

        return this.lista.get(indice);
    }
   // Actualizar los datos de la tabla
public void cargarDatos(List<Platillo> lista) {

    this.lista = lista;

    DefaultTableModel modelo =
        (DefaultTableModel) this.tabla.getModel();

    modelo.setRowCount(0);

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
}


}


