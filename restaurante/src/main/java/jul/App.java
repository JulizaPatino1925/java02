
package jul;

import jul.infraestructura.ClienteRepositorioTXT;
import jul.infraestructura.ClienteRepositorioJSON;
import jul.infraestructura.PlatilloRepositorioTXT;
import jul.infraestructura.PlatilloRepositorioJSON;

import jul.presentacion.ClienteVentana;
import jul.presentacion.PlatilloVentana;

import jul.dominio.Cliente;
import jul.dominio.Platillo;

import java.util.List;

public class App {

    public static void main(String[] args) {

        try {

            String nombreArchivo = args[0];
            String tipoArchivo = args[1].toUpperCase();
            String tipoDato = args[2].toUpperCase();

            if (tipoDato.equals("CLIENTE")) {

                List<Cliente> clientes = null;

                if (tipoArchivo.equals("TXT")) {

                    ClienteRepositorioTXT repositorio =
                        new ClienteRepositorioTXT();
                    clientes = repositorio.obtenerClientes(nombreArchivo);

                } else if (tipoArchivo.equals("JSON")) {

                    ClienteRepositorioJSON repositorio =
                        new ClienteRepositorioJSON();
                    clientes = repositorio.obtenerClientes(nombreArchivo);
                }

                ClienteVentana ventana =
                    new ClienteVentana("Tabla de Clientes", 800, 600);

                ventana.show(clientes);

            } else if (tipoDato.equals("PLATILLO")) {

                List<Platillo> platillos = null;

                if (tipoArchivo.equals("TXT")) {

                    PlatilloRepositorioTXT repositorio =
                        new PlatilloRepositorioTXT();
                    platillos = repositorio.obtenerPlatillos(nombreArchivo);

                } else if (tipoArchivo.equals("JSON")) {

                    PlatilloRepositorioJSON repositorio =
                        new PlatilloRepositorioJSON();
                    platillos = repositorio.obtenerPlatillos(nombreArchivo);
                }

                PlatilloVentana ventana =
                    new PlatilloVentana("Tabla de Platillos", 800, 600);

                ventana.show(platillos);

            } else {

                System.out.println("Tipo de dato no valido.");
            }

        } catch (Exception e) {

            System.out.println("Error al ejecutar el programa: "
                + e.getMessage());
        }
    }
}
