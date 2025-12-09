package padroescomportamentais.memento_mercado;

public class PedidoEstadoEntregue implements PedidoEstado {

    private static PedidoEstadoEntregue instance = new PedidoEstadoEntregue();

    private PedidoEstadoEntregue() {}

    public static PedidoEstadoEntregue getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Entregue";
    }
}
