public class SistemaBanco {
    public static void main(String[] args) {
        // 1. Instanciando 2 objetos do tipo Cliente
        Cliente c1 = new Cliente("Ana Souza", "123.456.789-00");
        Cliente c2 = new Cliente("Carlos Lima", "987.654.321-11");

        // 2. Instanciando 2 objetos do tipo ContaBancaria associados aos Clientes
        ContaBancaria conta1 = new ContaBancaria("1001-X", 500.00, c1);
        ContaBancaria conta2 = new ContaBancaria("2002-Y", 1200.00, c2);

        // Exibindo dados iniciais
        conta1.exibirDados();
        conta2.exibirDados();

        // 3. Realizando operações de depósitos e saques
        System.out.println("\n--- Realizando Operações ---");
        
        conta1.depositar(250.00);  // Saldo vai para 750.0
        conta1.sacar(100.00);      // Saldo vai para 650.0

        conta2.sacar(1500.00);     // Deve falhar (saldo insuficiente)
        conta2.depositar(300.00);  // Saldo vai para 1500.0

        // 4. Exibindo dados atualizados das contas
        System.out.println("\n--- Estado Final das Contas ---");
        conta1.exibirDados();
        conta2.exibirDados();
    }
}