package simulacao;

import modelo.RestauranteContrato;

public class ResultadoSimulacao {
    public final String implementacao;
    public final int pedidosEsperados;
    public final int pedidosRegistrados;
    public final int pratosEntregues;
    public final int filaRestante;
    public final int pratosProntosRestantes;
    public final double caixaFinal;
    public final double caixaEsperada;
    public final int proximoId;
    public final long tempoMs;
    public final boolean consistente;

    public ResultadoSimulacao(RestauranteContrato restaurante, ConfigSimulacao config, long tempoMs) {
        this.implementacao = restaurante.getTipoImplementacao();
        this.pedidosEsperados = config.totalPedidosEsperados();
        this.pedidosRegistrados = restaurante.getTotalPedidosRegistrados();
        this.pratosEntregues = restaurante.getTotalPratosEntregues();
        this.filaRestante = restaurante.tamanhoFila();
        this.pratosProntosRestantes = restaurante.quantidadePratosProntos();
        this.caixaFinal = restaurante.getCaixa();
        this.caixaEsperada = pedidosEsperados * RestauranteContrato.PRECO_PADRAO;
        this.proximoId = restaurante.getProximoIdPedido();
        this.tempoMs = tempoMs;
        this.consistente = pedidosRegistrados == pedidosEsperados
                && pratosEntregues == pedidosEsperados
                && Math.abs(caixaFinal - caixaEsperada) < 0.01
                && filaRestante == 0
                && pratosProntosRestantes == 0
                && proximoId == pedidosEsperados + 1;
    }

    public void imprimir() {
        System.out.println("=== RELATORIO FINAL (" + implementacao + ") ===");
        System.out.println("Pedidos registrados: " + pedidosRegistrados + " (esperado: " + pedidosEsperados + ")");
        System.out.println("Pratos entregues: " + pratosEntregues);
        System.out.println("Fila restante: " + filaRestante);
        System.out.println("Pratos prontos restantes: " + pratosProntosRestantes);
        System.out.println("Caixa final: R$" + String.format("%.2f", caixaFinal));
        System.out.println("Caixa esperada: R$" + String.format("%.2f", caixaEsperada));
        System.out.println("Proximo ID: " + proximoId);
        System.out.println("Tempo total: " + tempoMs + " ms");
        if (consistente) {
            System.out.println(">>> RESULTADO CONSISTENTE <<<");
        } else {
            System.out.println(">>> INCONSISTENCIAS DETECTADAS <<<");
        }
    }
}
