
    public class PedidoExpress extends Pedido {

        public PedidoExpress(int idPedido, String direccionEntrega) {
            super(idPedido, direccionEntrega, "Compras Express");
        }

        // Sobrescritura
        @Override
        public void asignarRepartidor() {
            System.out.println("[Pedido Express]");
            System.out.println("Asignando repartidor...");
            System.out.println("-> Buscando repartidor más cercano...");
            System.out.println("-> Verificando disponibilidad inmediata... OK");
            System.out.println("-> Pedido asignado correctamente.");
        }

        // Sobrecarga
        @Override
        public void asignarRepartidor(String nombreRepartidor) {
            System.out.println("[Pedido Express]");
            System.out.println("Asignando pedido a " + nombreRepartidor + "...");
            System.out.println("-> Verificando disponibilidad inmediata... OK");
            System.out.println("-> Verificando cercanía del repartidor... OK");
            System.out.println("-> Pedido asignado correctamente a " + nombreRepartidor + ".");
        }
    }

