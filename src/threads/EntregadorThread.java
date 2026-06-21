package threads;

import modelo.PratoPronto;
import modelo.RestauranteContrato;
import modelo.RestauranteSincronizado;

public class EntregadorThread extends Thread {
    private final RestauranteContrato restaurante;
    private final String nomeEntregador;
    private final int maxEntregas;
    private final boolean verbose;

    public EntregadorThread(RestauranteContrato restaurante, String nomeEntregador,
                            int maxEntregas, boolean verbose) {
        super("Entregador-" + nomeEntregador);
        this.restaurante = restaurante;
        this.nomeEntregador = nomeEntregador;
        this.maxEntregas = maxEntregas;
        this.verbose = verbose;
    }

    @Override
    public void run() {
        int entregas = 0;
        int tentativasOciosas = 0;
        while (entregas < maxEntregas) {
            PratoPronto prato = obterPrato();
            if (prato == null) {
                tentativasOciosas++;
                if (tentativasOciosas > 200) {
                    break;
                }
                continue;
            }
            tentativasOciosas = 0;

            restaurante.registrarEntrega(RestauranteContrato.PRECO_PADRAO);
            if (verbose) {
                System.out.println("[" + getName() + "] Entregou " + prato
                        + " | caixa=R$" + String.format("%.2f", restaurante.getCaixa()));
            }
            entregas++;

            try {
                Thread.sleep(25);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private PratoPronto obterPrato() {
        try {
            if (restaurante instanceof RestauranteSincronizado) {
                return ((RestauranteSincronizado) restaurante).aguardarPratoPronto(50);
            }
            PratoPronto prato = restaurante.retirarPratoPronto();
            if (prato == null) {
                Thread.sleep(20);
            }
            return prato;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }
}
