
public class PedidoComida extends Pedido {

    public PedidoComida(int idPedido, String direccionEntrega) {
        super(idPedido, direccionEntrega, "Comida");
    }

    // Sobrescritura
    @Override
    public void asignarRepartidor() {
        System.out.println("[Pedido Comida]");
        System.out.println("Asignando repartidor...");
        System.out.println("-> Verificando mochila térmica... OK");
        System.out.println("-> Pedido asignado correctamente.");
    }

    // Sobrecarga
    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("[Pedido Comida]");
        System.out.println("Asignando pedido a " + nombreRepartidor + "...");
        System.out.println("-> Verificando mochila térmica de " + nombreRepartidor + "... OK");
        System.out.println("-> Pedido asignado correctamente a " + nombreRepartidor + ".");
    }
}