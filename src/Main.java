import modelo.RestauranteIngenuo;
import simulacao.ConfigSimulacao;
import simulacao.ResultadoSimulacao;
import simulacao.SimuladorRestaurante;

/**
 * Semana 1 - Implementacao ingenua sem protecao de concorrencia.
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== RESTAURANTE CONCORRENTE - IMPLEMENTACAO INGENUA ===");
        System.out.println();

        ConfigSimulacao config = ConfigSimulacao.padrao();
        ResultadoSimulacao resultado = SimuladorRestaurante.executar(new RestauranteIngenuo(), config);

        System.out.println();
        resultado.imprimir();
    }
}
