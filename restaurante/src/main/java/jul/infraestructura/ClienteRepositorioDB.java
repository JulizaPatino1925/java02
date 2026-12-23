
package jul.infraestructura;

import jul.dominio.Cliente;
import jul.dominio.Configuracion;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepositorioDB implements ClienteRepositorio {

    // Atributos
    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    // Constructor
    public ClienteRepositorioDB(Configuracion config) {
        this.DBUrl = config.getDBUrl();
        this.DBUser = config.getDBUser();
        this.DBPassword = config.getDBPass();
    }

    // Obtener todos los clientes
    @Override
    public List<Cliente> getAll() {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT cedula, nombre, telefono, direccion, email FROM cliente";

        try (
            Connection con = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            Statement stmt = con.createStatement();
            ResultSet res = stmt.executeQuery(sql)
        ) {

            while (res.next()) {

                Cliente cliente = new Cliente(
                    res.getString("cedula"),
                    res.getString("nombre"),
                    res.getString("telefono"),
                    res.getString("direccion"),
                    res.getString("email")
                );

                lista.add(cliente);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                "Error al consultar clientes en MySQL: " + e.getMessage(), e
            );
        }

        return lista;
    

}

     // Insertar un cliente
       @Override
      public boolean grabar(Cliente cliente) {

    String sql = "INSERT INTO cliente "
        + "(cedula, nombre, telefono, direccion, email) "
        + "VALUES (?, ?, ?, ?, ?)";

    try (
        Connection con = DriverManager.getConnection(
            DBUrl, DBUser, DBPassword
        );
        PreparedStatement stmt = con.prepareStatement(sql)
    ) {

        stmt.setString(1, cliente.getCedula());
        stmt.setString(2, cliente.getNombre());
        stmt.setString(3, cliente.getTelefono());
        stmt.setString(4, cliente.getDireccion());
        stmt.setString(5, cliente.getEmail());

        int filas = stmt.executeUpdate();

        return filas > 0;

    } catch (Exception e) {
        throw new RuntimeException(
            "Error al insertar cliente en MySQL: " + e.getMessage(), e
        );
    }
}


}
