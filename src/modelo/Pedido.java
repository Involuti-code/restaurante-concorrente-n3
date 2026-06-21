package modelo;

public class Pedido {
    private final int id;
    private final String item;
    private final String garcom;

    public Pedido(int id, String item, String garcom) {
        this.id = id;
        this.item = item;
        this.garcom = garcom;
    }

    public int getId() {
        return id;
    }

    public String getItem() {
        return item;
    }

    public String getGarcom() {
        return garcom;
    }

    @Override
    public String toString() {
        return "Pedido#" + id + " (" + item + ") - garcom " + garcom;
    }
}
