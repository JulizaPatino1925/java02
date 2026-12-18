package jul.infraestructura;

import jul.dominio.Medicina;
import java.util.List;

public interface MedicinaRepositorio {

    public List<Medicina> getAll();

}