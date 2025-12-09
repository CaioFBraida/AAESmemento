package padroescomportamentais.memento_mercado;

public class PedidoEstadoPago implements PedidoEstado {

    private static PedidoEstadoPago instance = new PedidoEstadoPago();

    private PedidoEstadoPago() {}

    public static PedidoEstadoPago getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Pago";
    }
}
