public class Pedido {

        private int idPedido;
        private String direccionEntrega;
        private String tipoPedido;

        // Constructor
        public Pedido(int idPedido, String direccionEntrega, String tipoPedido) {
            this.idPedido = idPedido;
            this.direccionEntrega = direccionEntrega;
            this.tipoPedido = tipoPedido;
        }

        // Método que será sobrescrito por las clases hijas
        public void asignarRepartidor() {
            System.out.println("Asignando repartidor para el pedido...");
        }

        // Método sobrecargado
        public void asignarRepartidor(String nombreRepartidor) {
            System.out.println("Asignando pedido a: " + nombreRepartidor);
        }

        // Getters
        public int getIdPedido() {
            return idPedido;
        }

        public String getDireccionEntrega() {
            return direccionEntrega;
        }

        public String getTipoPedido() {
            return tipoPedido;
        }

    }





