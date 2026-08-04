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

//////////================//////////================//////////================//////////================//////////================
//Polimorfismo
public class Animal {
    public void emitirSom(){
        System.out.println("Som genêrico");
    }
}

public class Cachorro extends Animal { 
    @Override
    public void emitirSom(){
        System.out.println("Latido");
    }
}
//////////================//////////================//////////================//////////================//////////================
//Classe Abstrata 
public abstract class Animal {
    public abstract void emitirSom();
    public void dormir() {
        System.out.println("Dormindo...");
    }
}

//Classe concreta que herda animal
public class Cachorro extends Animal{
    @Override
    public void emitirSom(){
        System.out.println("Latindo!");
    }
}

//////////================//////////================//////////================//////////================//////////================
//Interface
public interface Forma {
    double calcularArea();
}
public class Circulo implements Forma {
    private double raio;
    public Circulo(double r) {
        this.raio = r;
    }

    public double calcularArea() {
    return Math.PI ∗ raio ∗ raio;
    }
}