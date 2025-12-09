package padroescomportamentais.memento_mercado;

public class PedidoEstadoCriado implements PedidoEstado {

    private static PedidoEstadoCriado instance = new PedidoEstadoCriado();

    private PedidoEstadoCriado() {}

    public static PedidoEstadoCriado getInstance() {
        return instance;
    }

    public String getNomeEstado() {
        return "Criado";
    }
}

