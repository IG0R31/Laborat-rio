public class Item {
    private String nome;
    private int quantidade;

    public Item(String nome, int quantidade){
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public String verNome() {
        return nome;
    }
    public int verQuantidade(){
        return quantidade;
    }

    @Override
    public String toString(){
        return "Item: " + nome + ", Quantidade: " + quantidade;
    }
}
