public class Vinhos extends Item {
    private String tipo;
    private int disponivel;

    public Vinhos(String tipo, String nome, int disponivel){
        super(tipo, disponivel);
        this.tipo = tipo;
        this.disponivel = disponivel;
    }

    public String verTipo(){
        return tipo;
    }

    public int verDisponivel(){
        return disponivel;
    }

    @Override
    public String toString(){
        return "Tipo de Vinho: " + tipo + ", Nome: " + verNome() + ", Disponível: " + disponivel;
    }
}


