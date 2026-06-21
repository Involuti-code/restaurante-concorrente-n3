package simulacao;

public class ConfigSimulacao {
    public final int garcons;
    public final int cozinheiros;
    public final int entregadores;
    public final int pedidosPorGarcom;
    public final int intervaloGerenteMs;
    public final int ciclosGerente;
    public final boolean verbose;

    public ConfigSimulacao(int garcons, int cozinheiros, int entregadores,
                           int pedidosPorGarcom, int intervaloGerenteMs, int ciclosGerente, boolean verbose) {
        this.garcons = garcons;
        this.cozinheiros = cozinheiros;
        this.entregadores = entregadores;
        this.pedidosPorGarcom = pedidosPorGarcom;
        this.intervaloGerenteMs = intervaloGerenteMs;
        this.ciclosGerente = ciclosGerente;
        this.verbose = verbose;
    }

    public static ConfigSimulacao padrao() {
        return new ConfigSimulacao(2, 2, 2, 8, 120, 10, true);
    }

    public static ConfigSimulacao stress() {
        return new ConfigSimulacao(15, 15, 15, 20, 200, 5, false);
    }

    public int totalPedidosEsperados() {
        return garcons * pedidosPorGarcom;
    }
}
