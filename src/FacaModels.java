public class FacaModels extends Item{
    private String modelo;
    private int idade;

    public FacaModels(String modelo, int idade){
        super(modelo, idade);
        this.modelo = modelo;
        this.idade = idade;
    }

    public String verModelo(){
        return modelo;
    }

    public int verIdade(){
        return idade;
    }

    @Override
    public String toString(){
        return "Faca: " + modelo + ", Idade: " + idade + " anos.";
    }
}
