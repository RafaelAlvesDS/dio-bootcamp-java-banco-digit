
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		

	// Lista de contas do cliente
	java.util.List<Conta> contas = new java.util.ArrayList<>();

		boolean executando = true;
		while (executando) {
			System.out.println("\n=== MENU BANCO DIGITAL ===");
			System.out.println("1 - Depositar");
			System.out.println("2 - Sacar");
			System.out.println("3 - Transferir");
			System.out.println("4 - Ver Extrato");
			System.out.println("5 - Criar nova conta");
			System.out.println("6 - Listar contas do cliente");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");
			int opcao = scanner.nextInt();

			switch (opcao) {
				case 1:
					listarContas(contas);
					System.out.print("Digite o número da conta de destino para depósito: ");
					int numeroContaDeposito = scanner.nextInt();
					Conta contaDeposito = buscarContaPorNumero(contas, numeroContaDeposito);
					if (contaDeposito != null) {
						System.out.print("Valor para depositar: ");
						double valorDeposito = scanner.nextDouble();
						contaDeposito.depositar(valorDeposito);
					} else {
						System.out.println("Conta não encontrada!");
					}
					break;
				case 2:
					listarContas(contas);
					System.out.print("Digite o número da conta para saque: ");
					int numeroContaSaque = scanner.nextInt();
					Conta contaSaque = buscarContaPorNumero(contas, numeroContaSaque);
					if (contaSaque != null) {
						System.out.print("Valor para sacar: ");
						double valorSaque = scanner.nextDouble();
						contaSaque.sacar(valorSaque);
					} else {
						System.out.println("Conta não encontrada!");
					}
					break;
				case 3:
					listarContas(contas);
					System.out.print("Digite o número da conta de origem para transferência: ");
					int numeroContaOrigem = scanner.nextInt();
					Conta contaOrigem = buscarContaPorNumero(contas, numeroContaOrigem);
					System.out.print("Digite o número da conta de destino para transferência: ");
					int numeroContaDestino = scanner.nextInt();
					Conta contaDestino = buscarContaPorNumero(contas, numeroContaDestino);
					if (contaOrigem != null && contaDestino != null) {
						System.out.print("Valor para transferir: ");
						double valorTransferencia = scanner.nextDouble();
						contaOrigem.transferir(valorTransferencia, contaDestino);
					} else {
						System.out.println("Conta de origem ou destino não encontrada!");
					}
					break;
				case 4:
					listarContas(contas);
					System.out.print("Digite o número da conta para ver o extrato: ");
					int numeroContaExtrato = scanner.nextInt();
					Conta contaExtrato = buscarContaPorNumero(contas, numeroContaExtrato);
					if (contaExtrato != null) {
						contaExtrato.imprimirExtrato();
					} else {
						System.out.println("Conta não encontrada!");
					}
					break;				
				case 5:
					scanner.nextLine(); // Limpa buffer
					System.out.print("Digite o nome do cliente para a nova conta: ");
					String nomeNovoCliente = scanner.nextLine();
					Cliente novoCliente = new Cliente();
					novoCliente.setNome(nomeNovoCliente);
					System.out.println("Qual tipo de conta deseja criar?");
					System.out.println("1 - Conta Corrente");
					System.out.println("2 - Conta Poupança");
					int tipoConta = scanner.nextInt();
					Conta novaConta = null;
					if (tipoConta == 1) {
						novaConta = new ContaCorrente(novoCliente);
						System.out.println("Conta Corrente criada com sucesso!");
					} else if (tipoConta == 2) {
						novaConta = new ContaPoupanca(novoCliente);
						System.out.println("Conta Poupança criada com sucesso!");
					} else {
						System.out.println("Tipo de conta inválido!");
					}
					if (novaConta != null) {
						contas.add(novaConta);
					}
					break;
				case 6:
					listarContas(contas);
					break;
				case 0:
					executando = false;
					System.out.println("Saindo...");
					break;
				default:
					System.out.println("Opção inválida!");
			}

		}
		scanner.close();
	}

	private static void listarContas(java.util.List<Conta> contas) {
		System.out.println("Contas cadastradas:");
		for (Conta c : contas) {
			System.out.println(
				"Cliente: " + c.getCliente().getNome() +
				" | Agência: " + c.getAgencia() +
				" | Número: " + c.getNumero() +
				" | Saldo: " + String.format("%.2f", c.getSaldo()) +
				" | Tipo: " + c.getClass().getSimpleName()
			);
		}
	}

	private static Conta buscarContaPorNumero(java.util.List<Conta> contas, int numero) {
		for (Conta c : contas) {
			if (c.getNumero() == numero) {
				return c;
			}
		}
		return null;
	}
}
