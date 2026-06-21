package modelo;

public class PratoPronto {
    private final int pedidoId;
    private final String item;
    private final String cozinheiro;

    public PratoPronto(int pedidoId, String item, String cozinheiro) {
        this.pedidoId = pedidoId;
        this.item = item;
        this.cozinheiro = cozinheiro;
    }

    public int getPedidoId() {
        return pedidoId;
    }

    public String getItem() {
        return item;
    }

    public String getCozinheiro() {
        return cozinheiro;
    }

    @Override
    public String toString() {
        return "Prato do pedido#" + pedidoId + " (" + item + ") - cozinheiro " + cozinheiro;
    }
}
