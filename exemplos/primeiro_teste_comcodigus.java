//PRIMEIRO EXEMPLO — conceitos de POO em Java (JDK 25)
//Forma tradicional: public class + public static void main (compila em qualquer versão)

public class primeiro_teste_comcodigus {
    public static void main(String[] args) {
        //////////================//////////================//////////================
        // 1. CLASSE SIMPLES + CRIAÇÃO DE OBJETO
        Pessoa p = new Pessoa();
        p.nome = "Maria";
        p.idade = 30;
        p.apresentar();

        //////////================//////////================//////////================
        // 2. ENCAPSULAMENTO
        // O saldo só pode ser lido via getSaldo() e alterado via depositar().
        ContaBancaria conta = new ContaBancaria();
        conta.depositar(100);
        conta.depositar(-5);      // inválido: valor <= 0 é ignorado
        System.out.println("Saldo (encapsulamento): " + conta.getSaldo());

        //////////================//////////================//////////================
        // 3. HERANÇA
        // ContaPoupanca herda de Conta e adiciona renderJuros().
        ContaPoupanca poupanca = new ContaPoupanca();
        poupanca.depositar(1000);
        poupanca.sacar(200);
        poupanca.renderJuros();
        System.out.println("Saldo (herança + juros): " + poupanca.getSaldo());

        //////////================//////////================//////////================
        // 4. POLIMORFISMO
        // Mesma chamada (emitirSom) executa comportamentos diferentes conforme o tipo real.
        Animal generico = new Animal();
        Animal dog = new Cachorro();
        generico.emitirSom();   // "Som genérico"
        dog.emitirSom();        // "Latido"  — método sobrescrito

        //////////================//////////================//////////================
        // 5. CLASSE ABSTRATA
        // Não pode ser instanciada diretamente; define um contrato + comportamento padrão.
        AnimalAbstrato a = new CachorroAbstrato();
        a.emitirSom();          // "Latindo!"  — implementa o método abstrato
        a.dormir();             // "Dormindo..."  — herdado da classe abstrata

        //////////================//////////================//////////================
        // 6. INTERFACE
        // Define apenas o contrato (calcularArea); a classe implementa o comportamento.
        Forma f = new Circulo(2.0);
        System.out.println("Área do círculo: " + f.calcularArea());
    }
}

// ==================== CLASSES ====================

// Classe simples
class Pessoa {
    String nome;
    int idade;

    void apresentar() {
        System.out.println("Olá, meu nome é " + nome);
    }
}

// Encapsulamento: atributo privado, acesso por métodos públicos
class ContaBancaria {
    private double saldo;

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }
}

// Herança: Conta é a superclasse
class Conta {
    protected double saldo;

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
        }
    }
}

// ContaPoupanca herda de Conta e acrescenta renderJuros()
class ContaPoupanca extends Conta {
    public void renderJuros() {
        saldo *= 1.05;
    }
}

// Polimorfismo: superclasse com implementação padrão
class Animal {
    public void emitirSom() {
        System.out.println("Som genérico");
    }
}

// Cachorro sobrescreve emitirSom()
class Cachorro extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Latido");
    }
}

// Classe abstrata: não pode ser instanciada; pode ter método abstrato (sem corpo)
abstract class AnimalAbstrato {
    public abstract void emitirSom();

    public void dormir() {
        System.out.println("Dormindo...");
    }
}

// Classe concreta que herda da abstrata e implementa o método abstrato
class CachorroAbstrato extends AnimalAbstrato {
    @Override
    public void emitirSom() {
        System.out.println("Latindo!");
    }
}

// Interface: apenas o contrato
interface Forma {
    double calcularArea();
}

// Circulo implementa a interface Forma
class Circulo implements Forma {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}

// Classe Itens (sem 'public' — só uma classe public por arquivo)
class Itens {
    private String nome;
    private int quantidade;

    public Itens(String nome, int quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public String verNome() {
        return nome;
    }

    public int verQuantidade() {
        return quantidade;
    }
}