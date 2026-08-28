public class ContaBancaria {
    // Atributos privados
    private String numeroConta;
    private double saldo;
    private Cliente titular; // Associação entre classes (Objeto Cliente dentro da Conta)

    // Método Construtor
    public ContaBancaria(String numeroConta, double saldo, Cliente titular) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.titular = titular;
    }

    // Métodos Getters e Setters
    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    // Método para depositar
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado na conta " + this.numeroConta);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    // Método para sacar com validação de saldo
    public void sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado na conta " + this.numeroConta);
        } else {
            System.out.println("Saque não permitido na conta " + this.numeroConta + ": Saldo insuficiente ou valor inválido.");
        }
    }

    // Método para exibir dados da conta e do titular associado
    public void exibirDados() {
        System.out.println("\n==================================");
        System.out.println("Número da Conta: " + this.numeroConta);
        System.out.println("Titular: " + this.titular.getNome()); // Acessa o nome do cliente associado
        System.out.println("CPF do Titular: " + this.titular.getCpf());
        System.out.println("Saldo Atual: R$ " + this.saldo);
        System.out.println("==================================");
    }
}