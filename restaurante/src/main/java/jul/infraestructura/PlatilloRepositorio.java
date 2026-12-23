
package jul.infraestructura;

import jul.dominio.Platillo;
import java.util.List;

public interface PlatilloRepositorio {

    public List<Platillo> getAll();

    public boolean grabar(Platillo platillo);
}