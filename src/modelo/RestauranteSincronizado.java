package modelo;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Implementacao corrigida da Semana 2 com monitores, semaforos e ReadWriteLock.
 */
public class RestauranteSincronizado implements RestauranteContrato {
    private static final int CAPACIDADE_PRATOS_PRONTOS = 20;
    private static final int FOGOES_SIMULTANEOS = 4;

    private final Queue<Pedido> filaPedidos = new LinkedList<>();
    private final Queue<PratoPronto> pratosProntos = new LinkedList<>();

    private int proximoIdPedido = 1;
    private int totalPedidosRegistrados = 0;
    private int totalPratosEntregues = 0;
    private double caixa = 0.0;

    private final Semaphore vagasPratosProntos = new Semaphore(CAPACIDADE_PRATOS_PRONTOS);
    private final Semaphore fogoesDisponiveis = new Semaphore(FOGOES_SIMULTANEOS);
    private final ReentrantReadWriteLock lockFinanceiro = new ReentrantReadWriteLock();

    public Semaphore getFogoesDisponiveis() {
        return fogoesDisponiveis;
    }

    @Override
    public synchronized int registrarPedido(String item, String garcom) {
        int id = proximoIdPedido++;
        filaPedidos.add(new Pedido(id, item, garcom));
        totalPedidosRegistrados++;
        notifyAll();
        return id;
    }

    @Override
    public synchronized Pedido retirarProximoPedido() {
        if (filaPedidos.isEmpty()) {
            return null;
        }
        Pedido pedido = filaPedidos.poll();
        notifyAll();
        return pedido;
    }

    public synchronized Pedido aguardarPedido(long timeoutMs) throws InterruptedException {
        long fim = System.currentTimeMillis() + timeoutMs;
        while (filaPedidos.isEmpty()) {
            long restante = fim - System.currentTimeMillis();
            if (restante <= 0) {
                return null;
            }
            wait(restante);
        }
        Pedido pedido = filaPedidos.poll();
        notifyAll();
        return pedido;
    }

    @Override
    public synchronized int tamanhoFila() {
        return filaPedidos.size();
    }

    @Override
    public void adicionarPratoPronto(PratoPronto prato) throws InterruptedException {
        vagasPratosProntos.acquire();
        synchronized (this) {
            pratosProntos.add(prato);
            notifyAll();
        }
    }

    @Override
    public synchronized PratoPronto retirarPratoPronto() {
        if (pratosProntos.isEmpty()) {
            return null;
        }
        PratoPronto prato = pratosProntos.poll();
        vagasPratosProntos.release();
        notifyAll();
        return prato;
    }

    public synchronized PratoPronto aguardarPratoPronto(long timeoutMs) throws InterruptedException {
        long fim = System.currentTimeMillis() + timeoutMs;
        while (pratosProntos.isEmpty()) {
            long restante = fim - System.currentTimeMillis();
            if (restante <= 0) {
                return null;
            }
            wait(restante);
        }
        PratoPronto prato = pratosProntos.poll();
        vagasPratosProntos.release();
        notifyAll();
        return prato;
    }

    @Override
    public synchronized int quantidadePratosProntos() {
        return pratosProntos.size();
    }

    @Override
    public void registrarEntrega(double valor) {
        lockFinanceiro.writeLock().lock();
        try {
            totalPratosEntregues++;
            caixa += valor;
        } finally {
            lockFinanceiro.writeLock().unlock();
        }
    }

    @Override
    public int getProximoIdPedido() {
        synchronized (this) {
            return proximoIdPedido;
        }
    }

    @Override
    public int getTotalPedidosRegistrados() {
        synchronized (this) {
            return totalPedidosRegistrados;
        }
    }

    @Override
    public int getTotalPratosEntregues() {
        lockFinanceiro.readLock().lock();
        try {
            return totalPratosEntregues;
        } finally {
            lockFinanceiro.readLock().unlock();
        }
    }

    @Override
    public double getCaixa() {
        lockFinanceiro.readLock().lock();
        try {
            return caixa;
        } finally {
            lockFinanceiro.readLock().unlock();
        }
    }

    public synchronized String obterSnapshotAuditoria() {
        lockFinanceiro.readLock().lock();
        try {
            return "pedidos=" + totalPedidosRegistrados
                    + ", fila=" + filaPedidos.size()
                    + ", prontos=" + pratosProntos.size()
                    + ", entregues=" + totalPratosEntregues
                    + ", caixa=R$" + String.format("%.2f", caixa);
        } finally {
            lockFinanceiro.readLock().unlock();
        }
    }

    @Override
    public String getTipoImplementacao() {
        return "SINCRONIZADA";
    }
}
