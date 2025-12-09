package padroescomportamentais.memento_mercado;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private PedidoEstado estado;
    private List<PedidoEstado> historico = new ArrayList<>();

    public PedidoEstado getEstado() {
        return this.estado;
    }

    public void setEstado(PedidoEstado estado) {
        this.estado = estado;
        this.historico.add(estado);
    }

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.historico.size() - 1) {
            throw new IllegalArgumentException("Índice inválido");
        }
        this.estado = this.historico.get(indice);
    }

    public List<PedidoEstado> getEstados() {
        return this.historico;
    }
}
