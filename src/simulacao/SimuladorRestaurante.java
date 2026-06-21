package simulacao;

import modelo.RestauranteContrato;
import threads.CozinheiroThread;
import threads.EntregadorThread;
import threads.GarcomThread;
import threads.GerenteThread;

public class SimuladorRestaurante {
    private static final String[] CARDAPIO = {"Pizza", "Lasanha", "Risoto", "Salada", "Sopa"};

    public static ResultadoSimulacao executar(RestauranteContrato restaurante, ConfigSimulacao config)
            throws InterruptedException {
        if (config.verbose) {
            System.out.println("Implementacao: " + restaurante.getTipoImplementacao());
            System.out.println("Threads: " + config.garcons + " garcons, " + config.cozinheiros
                    + " cozinheiros, " + config.entregadores + " entregadores, 1 gerente");
            System.out.println();
        }

        Thread[] garcons = new Thread[config.garcons];
        Thread[] cozinheiros = new Thread[config.cozinheiros];
        Thread[] entregadores = new Thread[config.entregadores];

        int totalPedidos = config.totalPedidosEsperados();
        int pedidosPorCozinheiro = (int) Math.ceil((double) totalPedidos / config.cozinheiros);
        int entregasPorEntregador = (int) Math.ceil((double) totalPedidos / config.entregadores);

        for (int i = 0; i < config.garcons; i++) {
            garcons[i] = new GarcomThread(restaurante, "G" + (i + 1), CARDAPIO, config.pedidosPorGarcom, config.verbose);
        }
        for (int i = 0; i < config.cozinheiros; i++) {
            cozinheiros[i] = new CozinheiroThread(restaurante, "C" + (i + 1), pedidosPorCozinheiro, config.verbose);
        }
        for (int i = 0; i < config.entregadores; i++) {
            entregadores[i] = new EntregadorThread(restaurante, "E" + (i + 1), entregasPorEntregador, config.verbose);
        }
        Thread gerente = new GerenteThread(restaurante, config.intervaloGerenteMs, config.ciclosGerente, config.verbose);

        long inicio = System.currentTimeMillis();

        for (Thread t : garcons) {
            t.start();
        }
        for (Thread t : cozinheiros) {
            t.start();
        }
        for (Thread t : entregadores) {
            t.start();
        }
        gerente.start();

        for (Thread t : garcons) {
            t.join();
        }
        for (Thread t : cozinheiros) {
            t.join();
        }
        for (Thread t : entregadores) {
            t.join();
        }
        gerente.join();

        long tempo = System.currentTimeMillis() - inicio;
        return new ResultadoSimulacao(restaurante, config, tempo);
    }
}
