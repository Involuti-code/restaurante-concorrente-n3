package modelo;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Implementacao ingenua da Semana 1: sem locks, sem synchronized, sem semaforos.
 */
public class RestauranteIngenuo implements RestauranteContrato {
    private final Queue<Pedido> filaPedidos = new LinkedList<>();
    private final List<PratoPronto> pratosProntos = new ArrayList<>();

    private int proximoIdPedido = 1;
    private int totalPedidosRegistrados = 0;
    private int totalPratosEntregues = 0;
    private double caixa = 0.0;

    @Override
    public int registrarPedido(String item, String garcom) {
        int id = proximoIdPedido++;
        Pedido pedido = new Pedido(id, item, garcom);
        filaPedidos.add(pedido);
        totalPedidosRegistrados++;
        return id;
    }

    @Override
    public Pedido retirarProximoPedido() {
        return filaPedidos.poll();
    }

    @Override
    public int tamanhoFila() {
        return filaPedidos.size();
    }

    @Override
    public void adicionarPratoPronto(PratoPronto prato) {
        pratosProntos.add(prato);
    }

    @Override
    public PratoPronto retirarPratoPronto() {
        if (pratosProntos.isEmpty()) {
            return null;
        }
        return pratosProntos.remove(0);
    }

    @Override
    public int quantidadePratosProntos() {
        return pratosProntos.size();
    }

    @Override
    public void registrarEntrega(double valor) {
        totalPratosEntregues++;
        caixa += valor;
    }

    @Override
    public int getProximoIdPedido() {
        return proximoIdPedido;
    }

    @Override
    public int getTotalPedidosRegistrados() {
        return totalPedidosRegistrados;
    }

    @Override
    public int getTotalPratosEntregues() {
        return totalPratosEntregues;
    }

    @Override
    public double getCaixa() {
        return caixa;
    }

    @Override
    public String getTipoImplementacao() {
        return "INGENUA";
    }
}
