import java.util.ArrayList;

public class Estoque {
    private ArrayList<Item> itens;

    public Estoque() {
        itens = new ArrayList<>();
    }


    public void adicionarItem(Item item) {
        itens.add(item);
    }


    public void adicionarItemV(String tipo, String nome, int disponivel) {
        itens.add(new Vinhos(tipo, nome, disponivel));
    }

    public void adicionarItemF(String modelo, int idade) {
        itens.add(new FacaModels(modelo, idade));
    }

    public void mostrarInventario() {
        for (Item item : itens) {
            System.out.println(item.toString());
        }
    }

    public void mostrarInventario(String tipo) {
        for (Item item : itens) {
            if (item instanceof Vinhos && ((Vinhos) item).verTipo().equalsIgnoreCase(tipo)) {
                System.out.println(item.toString());
            } else if (item instanceof FacaModels && ((FacaModels) item).verModelo().equalsIgnoreCase(tipo)) {
                System.out.println(item.toString());
            }
        }
    }
}