package app;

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

    }
    
}
