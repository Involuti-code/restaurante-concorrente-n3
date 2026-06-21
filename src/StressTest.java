import modelo.RestauranteContrato;
import modelo.RestauranteSincronizado;
import simulacao.ConfigSimulacao;
import simulacao.ResultadoSimulacao;
import threads.CozinheiroThread;
import threads.EntregadorThread;
import threads.GarcomThread;
import threads.GerenteThread;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Semana 2 - Teste de stress com ExecutorService e alto volume de threads.
 */
public class StressTest {
    private static final String[] CARDAPIO = {"Pizza", "Lasanha", "Risoto", "Salada", "Sopa"};

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== TESTE DE STRESS - EXECUTORSERVICE ===");
        ConfigSimulacao config = ConfigSimulacao.stress();
        RestauranteContrato restaurante = new RestauranteSincronizado();

        int totalThreads = config.garcons + config.cozinheiros + config.entregadores + 1;
        System.out.println("Threads simultaneas: " + totalThreads);
        System.out.println("Pedidos esperados: " + config.totalPedidosEsperados());
        System.out.println();

        ExecutorService pool = Executors.newFixedThreadPool(totalThreads);
        List<Runnable> tarefas = new ArrayList<>();

        int totalPedidos = config.totalPedidosEsperados();
        int pedidosPorCozinheiro = (int) Math.ceil((double) totalPedidos / config.cozinheiros);
        int entregasPorEntregador = (int) Math.ceil((double) totalPedidos / config.entregadores);

        for (int i = 0; i < config.garcons; i++) {
            GarcomThread garcom = new GarcomThread(restaurante, "S-G" + (i + 1), CARDAPIO, config.pedidosPorGarcom, false);
            tarefas.add(garcom);
        }
        for (int i = 0; i < config.cozinheiros; i++) {
            CozinheiroThread cozinheiro = new CozinheiroThread(restaurante, "S-C" + (i + 1), pedidosPorCozinheiro, false);
            tarefas.add(cozinheiro);
        }
        for (int i = 0; i < config.entregadores; i++) {
            EntregadorThread entregador = new EntregadorThread(restaurante, "S-E" + (i + 1), entregasPorEntregador, false);
            tarefas.add(entregador);
        }
        GerenteThread gerente = new GerenteThread(restaurante, config.intervaloGerenteMs, config.ciclosGerente, false);
        tarefas.add(gerente);

        long inicio = System.currentTimeMillis();
        for (Runnable tarefa : tarefas) {
            pool.execute(tarefa);
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.MINUTES);
        long tempo = System.currentTimeMillis() - inicio;

        ResultadoSimulacao resultado = new ResultadoSimulacao(restaurante, config, tempo);
        System.out.println();
        resultado.imprimir();
    }
}
