package app;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;

import modelo.Cliente;
import modelo.Pedido;

public class Main {
    public static void main(String[] args){

        //Listas de clientes y pedidos
         List<Cliente> clientes = Arrays.asList(
            new Cliente(1, "Juan Pérez", "juan@example.com"),
            new Cliente(2, "María López", "maria@example.com"),
            new Cliente(3, "Carlos García", "carlos@example.com")
        );

         List<Pedido> pedidos = Arrays.asList(
            new Pedido(1, 1, "Teclado", 2),
            new Pedido(2, 1, "Ratón", 1),
            new Pedido(3, 2, "Monitor", 1),
            new Pedido(4, 3, "Impresora", 1),
            new Pedido(5, 3, "Auriculares", 3)
        );

        //Guardar los objetos en datos.dat

         try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("datos.dat"))) {
            oos.writeObject(clientes);
            oos.writeObject(pedidos);
            System.out.println(" Datos guardados correctamente en datos.dat");
        } catch (IOException e) {
            System.err.println(" Error al guardar los datos: " + e.getMessage());
        }

        //Exportar los objetos a un archivo CSV
        exportarCSV("clientes.csv", clientes);
        exportarCSV("pedidos.csv", pedidos);
    }

    private static void exportarCSV(String nombreArchivo, List<?> lista) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreArchivo))) {
            for (Object obj : lista) {
                pw.println(obj.toString());
            }
            System.out.println("Archivo " + nombreArchivo + " creado correctamente.");
        } catch (IOException e) {
            System.err.println("Error al crear el archivo CSV: " + e.getMessage());
        }
    }
    
}
