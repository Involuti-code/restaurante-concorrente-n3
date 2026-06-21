import modelo.RestauranteIngenuo;
import modelo.RestauranteSincronizado;
import simulacao.ConfigSimulacao;
import simulacao.ResultadoSimulacao;
import simulacao.SimuladorRestaurante;

/**
 * Semana 2 - Comparativo entre implementacao ingenua e sincronizada.
 */
public class MainComparativo {
    public static void main(String[] args) throws InterruptedException {
        ConfigSimulacao config = new ConfigSimulacao(2, 2, 2, 8, 120, 10, false);

        System.out.println("=== COMPARATIVO SEMANA 1 vs SEMANA 2 ===");
        System.out.println("Configuracao: " + config.garcons + " garcons, " + config.cozinheiros
                + " cozinheiros, " + config.entregadores + " entregadores");
        System.out.println("Pedidos esperados: " + config.totalPedidosEsperados());
        System.out.println();

        System.out.println("--- Executando implementacao INGENUA ---");
        ResultadoSimulacao ingenuo = SimuladorRestaurante.executar(new RestauranteIngenuo(), config);
        ingenuo.imprimir();

        System.out.println();
        System.out.println("--- Executando implementacao SINCRONIZADA ---");
        ResultadoSimulacao sincronizado = SimuladorRestaurante.executar(new RestauranteSincronizado(), config);
        sincronizado.imprimir();

        System.out.println();
        System.out.println("=== TABELA COMPARATIVA ===");
        System.out.printf("%-25s %-12s %-12s%n", "Metrica", "Ingenua", "Sincronizada");
        System.out.println("--------------------------------------------------------");
        imprimirLinha("Pedidos registrados", ingenuo.pedidosRegistrados, sincronizado.pedidosRegistrados);
        imprimirLinha("Pratos entregues", ingenuo.pratosEntregues, sincronizado.pratosEntregues);
        imprimirLinha("Fila restante", ingenuo.filaRestante, sincronizado.filaRestante);
        imprimirLinha("Pratos prontos rest.", ingenuo.pratosProntosRestantes, sincronizado.pratosProntosRestantes);
        imprimirLinhaDouble("Caixa (R$)", ingenuo.caixaFinal, sincronizado.caixaFinal);
        imprimirLinha("Proximo ID", ingenuo.proximoId, sincronizado.proximoId);
        imprimirLinha("Tempo (ms)", (int) ingenuo.tempoMs, (int) sincronizado.tempoMs);
        imprimirLinha("Consistente (1=sim)", ingenuo.consistente ? 1 : 0, sincronizado.consistente ? 1 : 0);
    }

    private static void imprimirLinha(String metrica, int ingenuo, int sincronizado) {
        System.out.printf("%-25s %-12d %-12d%n", metrica, ingenuo, sincronizado);
    }

    private static void imprimirLinhaDouble(String metrica, double ingenuo, double sincronizado) {
        System.out.printf("%-25s %-12.2f %-12.2f%n", metrica, ingenuo, sincronizado);
    }
}
