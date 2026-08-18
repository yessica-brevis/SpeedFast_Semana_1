//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                // Crear objetos de cada tipo de pedido
                PedidoComida pedidoComida =
                        new PedidoComida(1, "Puerto Montt");

                PedidoEncomienda pedidoEncomienda =
                        new PedidoEncomienda(2, "Frutillar");

                PedidoExpress pedidoExpress =
                        new PedidoExpress(3, "Puerto Varas");


                // ==========================================
                // POLIMORFISMO - SOBRESCRITURA (OVERRIDE)
                // ==========================================

                System.out.println("======================================");
                System.out.println("     SOBRESCRITURA (OVERRIDE)");
                System.out.println("======================================");

                Pedido[] pedidos = {
                        pedidoComida,
                        pedidoEncomienda,
                        pedidoExpress
                };

                for (Pedido pedido : pedidos) {
                    pedido.asignarRepartidor();
                    System.out.println();
                }


                // ==========================================
                // SOBRECARGA (OVERLOAD)
                // ==========================================

                System.out.println("======================================");
                System.out.println("       SOBRECARGA (OVERLOAD)");
                System.out.println("======================================");

                pedidoComida.asignarRepartidor("Luis Castillo");

                System.out.println();

                pedidoEncomienda.asignarRepartidor("Jimena Soto");

                System.out.println();

                pedidoExpress.asignarRepartidor("Guillermo Fuentes");
            }
        }