package jul.presentacion;

import jul.dominio.Cliente;

import java.util.List;

public class ClienteConsola {

    public void mostrarClientes(List<Cliente> clientes) {

        for (Cliente cliente : clientes) {

            System.out.println("Cedula: " + cliente.getCedula());
            System.out.println("Nombre: " + cliente.getNombre());
            System.out.println("Telefono: " + cliente.getTelefono());
            System.out.println("Direccion: " + cliente.getDireccion());
            System.out.println("Email: " + cliente.getEmail());

            
        }
    }
}