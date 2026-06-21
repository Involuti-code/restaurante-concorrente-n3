import modelo.RestauranteSincronizado;
import simulacao.ConfigSimulacao;
import simulacao.ResultadoSimulacao;
import simulacao.SimuladorRestaurante;

/**
 * Semana 2 - Implementacao corrigida com mecanismos de concorrencia.
 */
public class MainSincronizado {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== RESTAURANTE CONCORRENTE - IMPLEMENTACAO SINCRONIZADA ===");
        System.out.println();

        ConfigSimulacao config = ConfigSimulacao.padrao();
        ResultadoSimulacao resultado = SimuladorRestaurante.executar(new RestauranteSincronizado(), config);

        System.out.println();
        resultado.imprimir();
    }
}
