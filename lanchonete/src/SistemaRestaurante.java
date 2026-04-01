import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaRestaurante {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Carrinho carrinho = new Carrinho();
    // Lista para armazenar usuários cadastrados em memória
    private static final List<Usuario> usuarios = new ArrayList<>();

    private static final Produto[] cardapio = {
            new Produto("Cachorro-Quente", 15.00),
            new Produto("Sushi", 45.00),
            new Produto("Pizza", 55.00),
            new Produto("Baguncinha", 22.00)
    };

    public static void main(String[] args) {
        // Usuário padrão para teste rápido
        usuarios.add(new Usuario("admin", "1234"));

        boolean executando = true;
        while (executando) {
            System.out.println("\n--- 📝 BEM-VINDO AO RESTAURANTE ---");
            System.out.println("1. Fazer Login");
            System.out.println("2. Cadastrar Novo Usuário");
            System.out.println("3. Sair do Programa");
            System.out.print("Escolha: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1" -> {
                    if (realizarLogin()) menuPrincipal();
                }
                case "2" -> realizarCadastro();
                case "3" -> {
                    System.out.println("Encerrando sistema...");
                    executando = false;
                }
                default -> System.out.println("❌ Opção inválida!");
            }
        }
    }

    private static void realizarCadastro() {
        System.out.println("\n--- 📝 NOVO CADASTRO ---");
        System.out.print("Defina seu usuário: ");
        String login = scanner.nextLine();
        System.out.print("Defina sua senha: ");
        String senha = scanner.nextLine();

        usuarios.add(new Usuario(login, senha));
        System.out.println("✅ Cadastro realizado com sucesso! Agora você pode fazer login.");
    }

    private static boolean realizarLogin() {
        System.out.println("\n--- 🔐 LOGIN ---");
        System.out.print("Usuário: ");
        String user = scanner.nextLine();
        System.out.print("Senha: ");
        String pass = scanner.nextLine();

        for (Usuario u : usuarios) {
            if (u.getLogin().equals(user) && u.getSenha().equals(pass)) {
                System.out.println("✅ Acesso concedido!");
                return true;
            }
        }

        System.out.println("❌ Erro: Usuário ou senha incorretos.");
        return false;
    }

    private static void menuPrincipal() {
        String opcao;
        do {
            System.out.println("\n--- 🛒 CARRINHO DE COMPRAS ---");
            System.out.println("1. Ver Cardápio / Adicionar");
            System.out.println("2. Consultar Carrinho");
            System.out.println("3. Editar Quantidade");
            System.out.println("4. Excluir Item");
            System.out.println("5. Finalizar e Logout");
            System.out.print("Escolha: ");
            opcao = scanner.nextLine();

            switch (opcao) {
                case "1" -> mostrarCardapio();
                case "2" -> carrinho.listarItens();
                case "3" -> editarCarrinho();
                case "4" -> excluirCarrinho();
                case "5" -> System.out.println("Finalizando pedido... Logout efetuado.");
                default -> System.out.println("❌ Opção inválida!");
            }
        } while (!opcao.equals("5"));
    }


    private static void mostrarCardapio() {
        System.out.println("\n--- 🌭 CARDÁPIO ---");
        for (int i = 0; i < cardapio.length; i++) {
            System.out.printf("%d. %s - R$ %.2f\n", i + 1, cardapio[i].getNome(), cardapio[i].getPreco());
        }
        System.out.print("Escolha o número do produto: ");
        int itemIdx = Integer.parseInt(scanner.nextLine()) - 1;
        System.out.print("Quantidade: ");
        int qtd = Integer.parseInt(scanner.nextLine());

        carrinho.adicionar(cardapio[itemIdx], qtd);
    }

    private static void editarCarrinho() {
        carrinho.listarItens();
        System.out.print("Qual item deseja editar (número)? ");
        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        System.out.print("Nova quantidade: ");
        int novaQtd = Integer.parseInt(scanner.nextLine());
        carrinho.editar(idx, novaQtd);
    }

    private static void excluirCarrinho() {
        carrinho.listarItens();
        System.out.print("Qual item deseja excluir (número)? ");
        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        carrinho.remover(idx);
    }
}