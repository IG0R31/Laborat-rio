public class Main {
    public static void main(String[] args) {

        Estoque estoque = new Estoque();

        Item item1 = new Item("Queijo",  12);
        Vinhos tipo = new Vinhos("Tinto", "Zachetti", 32);
        FacaModels modelo = new FacaModels("Kunai", 106);

        estoque.adicionarItem(item1);
        estoque.adicionarItem(tipo);
        estoque.adicionarItem(modelo);

        estoque.mostrarInventario();
    }
}