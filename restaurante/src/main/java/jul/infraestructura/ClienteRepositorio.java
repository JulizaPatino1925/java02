package jul.infraestructura;

import jul.dominio.Cliente;
import java.util.List;

public interface ClienteRepositorio {

    public List<Cliente> getAll();

}