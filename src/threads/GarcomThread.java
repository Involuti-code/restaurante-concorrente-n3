package threads;

import modelo.Pedido;
import modelo.RestauranteContrato;

public class GarcomThread extends Thread {
    private final RestauranteContrato restaurante;
    private final String nomeGarcom;
    private final String[] cardapio;
    private final int quantidadePedidos;
    private final boolean verbose;

    public GarcomThread(RestauranteContrato restaurante, String nomeGarcom, String[] cardapio,
                        int quantidadePedidos, boolean verbose) {
        super("Garcom-" + nomeGarcom);
        this.restaurante = restaurante;
        this.nomeGarcom = nomeGarcom;
        this.cardapio = cardapio;
        this.quantidadePedidos = quantidadePedidos;
        this.verbose = verbose;
    }

    @Override
    public void run() {
        for (int i = 0; i < quantidadePedidos; i++) {
            String item = cardapio[i % cardapio.length];
            int id = restaurante.registrarPedido(item, nomeGarcom);
            if (verbose) {
                System.out.println("[" + getName() + "] Registrou " + new Pedido(id, item, nomeGarcom)
                        + " | fila=" + restaurante.tamanhoFila());
            }
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
