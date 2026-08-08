import java.util.ArrayList;

public class Estoque {
    private ArrayList<Item>itens;

    public Estoque(){
        itens = new ArrayList<>();
    }

    public void adicionarItem(Item item){
        itens.add(item);
    }

    public void mostrarInventario(){
        for(Item item: itens){
            System.out.println(item.toString());
        }
    }
}
