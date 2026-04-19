import java.util.ArrayList;
import java.util.Scanner;

public class Jogador {

    private int id;
    private String nome;
    private double[] pts;
    public ArrayList<Jogador> jogadores = new ArrayList<>();


    public void setId(int id){
        this.id = id;
    }

    public int getId(){
        return id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPts(double[] pts) {
        this.pts= pts;

    }

    double calcularMedia(){

        double soma = 0;

        for (double pt : pts) {
            soma += pt;

        }

        return soma / pts.length;
    }
    String MedirRank(){
        if (calcularMedia() >= 7) return "Lendario";
        else if (calcularMedia() >= 5) return "intermediario";
        else return "iniciante";

    }

    public void printarRank() {
        double media = calcularMedia();
        String rank = MedirRank();

        System.out.println("Seja bem vindo!");
        System.out.println("Jogador: " + nome);
        System.out.println("Média: " + media);
        System.out.println("Rank: " + rank);

    }
    public void printarJ() {
        String rank = MedirRank();

        System.out.println("=================");
        System.out.println("Jogador: " + nome);
        System.out.println("Rank: " + rank);

    }
    public void printarIds(){
        System.out.println("========");
        System.out.println("Jogador: " + nome);
        System.out.println("Id " + id);
    }
    public void printarJogadores(){
        if (jogadores.isEmpty()) System.out.println("Nenhum jogador registrado");
        for (Jogador j: jogadores){
            j.printarJ();
        }
    }
    public void registrarJogadores(){
        boolean idValido = false;
        Scanner teclado = new Scanner(System.in);
        Jogador jogador = new Jogador();
        System.out.println("digite o nome do jogador: ");
        String placeName = teclado.nextLine();
        jogador.setNome(placeName);

        do {
            try {
                System.out.println("digite o id do jogador");
                int placeId = Integer.parseInt(teclado.nextLine());
                jogador.setId(placeId);
                idValido = true;
            } catch (NumberFormatException e) {
                System.out.println("O identificador precisa conter somente numeros.");
            }

        } while (!idValido);

        double[] pts = new double[3];

        for (int i = 0; i < pts.length; i++) {
            System.out.println("Digite a pontuação " + (i + 1) + ": ");
            pts[i] = teclado.nextDouble();
        }
        jogador.setPts(pts);
        jogadores.add(jogador);
        jogador.printarRank();

    }
    public void removerJogadores() {
        boolean isValid = false;
        int opcao;
        Scanner teclado = new Scanner(System.in);
        if (jogadores.isEmpty()) {
            System.out.println("nehumm jogador encontrado");
        }
        else {
            do {

                System.out.println("Qual Jogador deseja remover?");

                for (Jogador j : jogadores) {
                    j.printarIds();

                }

                System.out.println("1 - Remover jogadores");
                System.out.println("0 - Sair");

                opcao = teclado.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.println("digite o id do jogador que voce deseja remover");
                        int idRemover = teclado.nextInt();
                        boolean removido = jogadores.removeIf(j -> j.getId() == idRemover);

                        if (removido) System.out.println("removido com sucesso");
                        else System.out.println("id nao encontrado");

                        System.out.println("1 - continuar removendo");

                        break;

                    case 0:
                        System.out.println("saindo...");
                        isValid = true;
                        break;

                }

            } while (!isValid);
        }
    }

}
