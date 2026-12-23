
package jul.infraestructura;

import jul.dominio.Platillo;
import jul.dominio.Configuracion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PlatilloRepositorioDB implements PlatilloRepositorio {

    // Atributos
    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    private String sqlConsultaPorCodigo ="SELECT 1 FROM platillo WHERE id_platillo = ?";
    private String sqlInsert ="INSERT INTO platillo (id_platillo, nombre, descripcion, precio, disponible) VALUES (?, ?, ?, ?, ?)";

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

    // Verificar si existe un platillo
    private boolean existe(String id) {

        try (
            Connection con = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            PreparedStatement stmt = con.prepareStatement(sqlConsultaPorCodigo)
        ) {

            stmt.setString(1, id);

            try (ResultSet res = stmt.executeQuery()) {
                return res.next();
            }

        } catch (Exception e) {
            throw new RuntimeException(
                "Error al verificar el platillo: " + e.getMessage(), e
            );
        }
    }


        // Insertar un nuevo platillo
         @Override
        public boolean grabar(Platillo platillo) {

        if (existe(platillo.getIdPlatillo())) {
        return false;
    }

      try (
        Connection con = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
        PreparedStatement stmt = con.prepareStatement(sqlInsert)
    ) {

        stmt.setString(1, platillo.getIdPlatillo());
        stmt.setString(2, platillo.getNombre());
        stmt.setString(3, platillo.getDescripcion());
        stmt.setDouble(4, platillo.getPrecio());
        stmt.setBoolean(5, platillo.getDisponible());

        int filas = stmt.executeUpdate();

        return filas > 0;

    } catch (Exception e) {
        throw new RuntimeException(
            "Error al guardar el platillo en MySQL: " + e.getMessage(), e
        );
    }
  }
}

