
package jul.presentacion;

import jul.dominio.Medicina;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;

public class MedicinaTabla {

    // Atributos
    private JScrollPane panel;
    private JTable tabla;
    private List<Medicina> lista;

    // Constructor
    public MedicinaTabla(List<Medicina> lista) {
    this.lista = lista;

        // Creación de columnas
        String[] columnas = {
           
            "Id",
            "Nombre",
            "Precio",
            "Stock",
	    "Laboratorio",
            "Vencimiento"
        };

        // Configuración del modelo de datos
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        // Recorrer la lista de medicinas
        for (Medicina medicina : lista) {

            Object[] fila = {
                medicina.getId(),
                medicina.getNombre(),
                medicina.getPrecio(),
                medicina.getStock(),
                medicina.getLaboratorio(),
                medicina.getFechaVencimiento()
            };

            modelo.addRow(fila);
        }

        // Crear la tabla
         this.tabla = new JTable(modelo);

        // Crear el panel con desplazamiento
        panel = new JScrollPane(tabla);
    }

    // Métodos
    public JScrollPane getPanel() {return panel;}
    public JTable getTabla() {return tabla;}
    public Medicina getMedicinaSeleccionada(){
     int fila = tabla.getSelectedRow ();
	if (fila == -1) return null;
     int indice = tabla.convertRowIndexToModel(fila);
     return lista.get(indice);
    
 }
}
