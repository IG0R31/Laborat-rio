//PRIMEIRO EXEMPLO
public class Pessoa {
    String nome;
    int idade; 

    void apresentar(){
        System.out.println("Olá Marilene, meu nome é" + nome);
    }

}
//Criação Objeto
Pessoa p = new Pessoa();
p.nome = "Maria";
p.idade = 30;
p.apresentar();

//////////================//////////================//////////================//////////================//////////================
/// Encapsulamento 
public class ContaBancaria{
    private double saldo; 

    public double getSaldo(){
        return saldo;
    }

    public void depositar(double valor) { 
        if (valor > 0) {
            saldo += valor;
        }
    }
}

//////////================//////////================//////////================//////////================//////////================
//Herança
public class Conta {
    protected double saldo;
    public void sacar(double valor){
        saldo -= valor;
    }
}

public class ContaPoupanca extends Conta{
    public void renderJuros(){
        if (valor > 0){
            saldo *= 1.05;
        }
    }
}