package jul.presentacion;

import jul.dominio.Platillo;

import java.util.List;

public class PlatilloConsola {

    public void mostrarPlatillos(List<Platillo> platillos) {

        for (Platillo platillo : platillos) {

            System.out.println("Codigo: " + platillo.getIdPlatillo());
            System.out.println("Nombre: " + platillo.getNombre());
            System.out.println("Descripcion: " + platillo.getDescripcion());
            System.out.println("Precio: " + platillo.getPrecio());
            System.out.println("Disponible: " + platillo.getDisponible());

            
        }
    }
}