package padroescomportamentais.memento_mercado;

public class PedidoEstadoEnviado implements PedidoEstado {

    private static PedidoEstadoEnviado instance = new PedidoEstadoEnviado();

    private PedidoEstadoEnviado() {}

    public static PedidoEstadoEnviado getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Enviado";
    }
}
