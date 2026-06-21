package modelo;

public interface RestauranteContrato {
    double PRECO_PADRAO = 25.0;

    int registrarPedido(String item, String garcom);

    Pedido retirarProximoPedido();

    int tamanhoFila();

    void adicionarPratoPronto(PratoPronto prato) throws InterruptedException;

    PratoPronto retirarPratoPronto();

    int quantidadePratosProntos();

    void registrarEntrega(double valor);

    int getProximoIdPedido();

    int getTotalPedidosRegistrados();

    int getTotalPratosEntregues();

    double getCaixa();

    String getTipoImplementacao();
}
