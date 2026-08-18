
    public class PedidoEncomienda extends Pedido {

        public PedidoEncomienda(int idPedido, String direccionEntrega) {
            super(idPedido, direccionEntrega, "Encomienda");
        }

        // Sobrescritura
        @Override
        public void asignarRepartidor() {
            System.out.println("[Pedido Encomienda]");
            System.out.println("Asignando repartidor...");
            System.out.println("-> Validando peso y embalaje... OK");
            System.out.println("-> Pedido asignado correctamente.");
        }

        // Sobrecarga
        @Override
        public void asignarRepartidor(String nombreRepartidor) {
            System.out.println("[Pedido Encomienda]");
            System.out.println("Asignando pedido a " + nombreRepartidor + "...");
            System.out.println("-> Verificando peso de la encomienda... OK");
            System.out.println("-> Verificando embalaje... OK");
            System.out.println("-> Pedido asignado correctamente a " + nombreRepartidor + ".");
        }
    }

