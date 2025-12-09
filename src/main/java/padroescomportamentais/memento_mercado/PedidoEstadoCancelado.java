package padroescomportamentais.memento_mercado;

public class PedidoEstadoCancelado implements PedidoEstado {

    private static PedidoEstadoCancelado instance = new PedidoEstadoCancelado();

    private PedidoEstadoCancelado() {}

    public static PedidoEstadoCancelado getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Cancelado";
    }
}
