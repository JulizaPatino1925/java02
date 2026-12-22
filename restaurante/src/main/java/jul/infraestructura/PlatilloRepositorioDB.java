
package jul.infraestructura;

import jul.dominio.Platillo;
import jul.dominio.Configuracion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PlatilloRepositorioDB implements PlatilloRepositorio {

    // Atributos
    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    // Constructor
    public PlatilloRepositorioDB(Configuracion config) {
        this.DBUrl = config.getDBUrl();
        this.DBUser = config.getDBUser();
        this.DBPassword = config.getDBPass();
    }

    // Obtener todos los platillos
    @Override
    public List<Platillo> getAll() {

        List<Platillo> lista = new ArrayList<>();

        String sql = "SELECT id_platillo, nombre, descripcion, precio, disponible FROM platillo";

        try (
            Connection con = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            Statement stmt = con.createStatement();
            ResultSet res = stmt.executeQuery(sql)
        ) {

            while (res.next()) {

                Platillo platillo = new Platillo(
                    res.getString("id_platillo"),
                    res.getString("nombre"),
                    res.getString("descripcion"),
                    res.getDouble("precio"),
                    res.getBoolean("disponible")
                );

                lista.add(platillo);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                "Error al consultar platillos en MySQL: " + e.getMessage(), e
            );
        }

        return lista;
    }
}
