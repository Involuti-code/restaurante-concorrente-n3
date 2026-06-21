package threads;

import modelo.RestauranteContrato;
import modelo.RestauranteSincronizado;

public class GerenteThread extends Thread {
    private final RestauranteContrato restaurante;
    private final int intervaloMs;
    private final int ciclos;
    private final boolean verbose;

    public GerenteThread(RestauranteContrato restaurante, int intervaloMs, int ciclos, boolean verbose) {
        super("Gerente");
        this.restaurante = restaurante;
        this.intervaloMs = intervaloMs;
        this.ciclos = ciclos;
        this.verbose = verbose;
    }

    @Override
    public void run() {
        for (int i = 0; i < ciclos; i++) {
            if (verbose) {
                System.out.println("[" + getName() + "] Auditoria: " + obterAuditoria());
            }
            try {
                Thread.sleep(intervaloMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private String obterAuditoria() {
        if (restaurante instanceof RestauranteSincronizado) {
            return ((RestauranteSincronizado) restaurante).obterSnapshotAuditoria();
        }
        return "pedidos=" + restaurante.getTotalPedidosRegistrados()
                + ", fila=" + restaurante.tamanhoFila()
                + ", prontos=" + restaurante.quantidadePratosProntos()
                + ", entregues=" + restaurante.getTotalPratosEntregues()
                + ", caixa=R$" + String.format("%.2f", restaurante.getCaixa());
    }
}
