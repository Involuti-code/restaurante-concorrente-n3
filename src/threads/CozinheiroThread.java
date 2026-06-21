package threads;

import modelo.Pedido;
import modelo.PratoPronto;
import modelo.RestauranteContrato;
import modelo.RestauranteSincronizado;

import java.util.concurrent.Semaphore;

public class CozinheiroThread extends Thread {
    private final RestauranteContrato restaurante;
    private final String nomeCozinheiro;
    private final int maxPreparos;
    private final boolean verbose;

    public CozinheiroThread(RestauranteContrato restaurante, String nomeCozinheiro,
                              int maxPreparos, boolean verbose) {
        super("Cozinheiro-" + nomeCozinheiro);
        this.restaurante = restaurante;
        this.nomeCozinheiro = nomeCozinheiro;
        this.maxPreparos = maxPreparos;
        this.verbose = verbose;
    }

    @Override
    public void run() {
        int preparados = 0;
        int tentativasOciosas = 0;
        Semaphore fogoes = restaurante instanceof RestauranteSincronizado
                ? ((RestauranteSincronizado) restaurante).getFogoesDisponiveis()
                : null;

        while (preparados < maxPreparos) {
            Pedido pedido = obterPedido();
            if (pedido == null) {
                tentativasOciosas++;
                if (tentativasOciosas > 200) {
                    break;
                }
                continue;
            }
            tentativasOciosas = 0;

            try {
                if (fogoes != null) {
                    fogoes.acquire();
                }
                Thread.sleep(40);
                PratoPronto prato = new PratoPronto(pedido.getId(), pedido.getItem(), nomeCozinheiro);
                restaurante.adicionarPratoPronto(prato);
                if (verbose) {
                    System.out.println("[" + getName() + "] Preparou " + prato
                            + " | pratos prontos=" + restaurante.quantidadePratosProntos());
                }
                preparados++;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            } finally {
                if (fogoes != null) {
                    fogoes.release();
                }
            }
        }
    }

    private Pedido obterPedido() {
        try {
            if (restaurante instanceof RestauranteSincronizado) {
                return ((RestauranteSincronizado) restaurante).aguardarPedido(50);
            }
            Pedido pedido = restaurante.retirarProximoPedido();
            if (pedido == null) {
                Thread.sleep(20);
            }
            return pedido;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }
}
