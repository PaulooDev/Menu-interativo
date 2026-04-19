import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

// ==================== MODEL ====================
class Pessoa {
    private String nome;
    private int idade;
    private int id;

    public Pessoa(String nome, int idade, int id) {
        setNome(nome);
        setIdade(idade);
        setId(id);
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        this.nome = nome;
    }

    public void setIdade(int idade) {
        if (idade < 0 || idade > 100) {
            throw new IllegalArgumentException("Idade deve estar entre 0 e 100");
        }
        this.idade = idade;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return "Nome: " + nome + ", Idade: " + idade + ", ID: " + id;
    }
}

// ==================== SISTEMA ====================
class SistemaMenus {
    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<Pessoa> pessoas = new ArrayList<>();

    public void iniciar() {
        int opcao;

        do {
            menuPrincipal();
            opcao = lerInt();

            switch (opcao) {
                case 1 -> registrarPessoa();
                case 2 -> listarPessoas();
                case 3 -> removerPessoa();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida");
            }

        } while (opcao != 0);
    }

    // ==================== MENUS ====================
    private void menuPrincipal() {
        System.out.println("\n===== MENU =====");
        System.out.println("1 - Registrar pessoa");
        System.out.println("2 - Listar pessoas");
        System.out.println("3 - Remover pessoa");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    // ==================== INPUT SEGURO ====================
    private int lerInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Digite um número válido: ");
            }
        }
    }

    // ==================== FUNCIONALIDADES ====================
    private void registrarPessoa() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        int id;
        while (true) {
            System.out.print("ID: ");
            try {
                id = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("ID deve ser numérico");
            }
        }

        int idade;
        while (true) {
            System.out.print("Idade: ");
            try {
                idade = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido");
            }
        }

        try {
            Pessoa pessoa = new Pessoa(nome, idade, id);
            pessoas.add(pessoa);

            System.out.println(
                    LocalDateTime.now().format(
                            DateTimeFormatter.ofPattern("'Registrado em' dd/MM/yyyy 'às' HH:mm")
                    )
            );

            System.out.println("Pessoa cadastrada com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarPessoas() {
        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada");
            return;
        }

        System.out.println("\n=== LISTA ===");
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }
    }

    private void removerPessoa() {
        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa para remover");
            return;
        }

        boolean continuar = true;

        while (continuar) {
            listarPessoas();

            System.out.print("Digite o ID para remover: ");
            int id = lerInt();

            boolean removido = pessoas.removeIf(p -> p.getId() == id);

            if (removido) {
                System.out.println("Removido com sucesso!");
            } else {
                System.out.println("ID não encontrado");
            }

            if (pessoas.isEmpty()) {
                System.out.println("Lista vazia, saindo...");
                break;
            }

            System.out.print("1 - Continuar | 0 - Sair: ");
            continuar = lerInt() == 1;
        }
    }
}


public class Main {
    public static void main(String[] args) {
        new SistemaMenus().iniciar();
    }
}