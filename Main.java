import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== Jogo de Batalha Simples ===");
        System.out.print("Nome do seu personagem: ");
        String nome = in.nextLine().trim();
        System.out.println("Escolha a classe: 1) Guerreiro 2) Mago 3) Arqueiro");
        int escolha = lerInt(in, 1, 3);

        Personagem jogador;
        switch (escolha) {
            case 1: jogador = PersonagemFactory.criar(PersonagemFactory.Tipo.GUERREIRO, nome); break;
            case 2: jogador = PersonagemFactory.criar(PersonagemFactory.Tipo.MAGO, nome); break;
            default: jogador = PersonagemFactory.criar(PersonagemFactory.Tipo.ARQUEIRO, nome); break;
        }

        // Criar inimigo aleatório
        Personagem inimigo = PersonagemFactory.criar(PersonagemFactory.Tipo.GUERREIRO, "Goblin Guerreiro");
        // Ajuste: inimigo pode variar com probabilidade
        if (Math.random() < 0.4) inimigo = PersonagemFactory.criar(PersonagemFactory.Tipo.MAGO, "Goblin Mago");
        else if (Math.random() < 0.8) inimigo = PersonagemFactory.criar(PersonagemFactory.Tipo.ARQUEIRO, "Goblin Arqueiro");

        System.out.println("Seu adversário será: " + inimigo.getNome());
        System.out.println("Iniciando batalha...");

        Batalha batalha = new Batalha(jogador, inimigo);
        // registrando observadores
        LoggerBatalha logger = new LoggerBatalha();
        HUD hud = new HUD();
        Estatisticas estat = new Estatisticas();

        batalha.registrarObservador(logger);
        batalha.registrarObservador(hud);
        batalha.registrarObservador(estat);

        // Rodar a batalha
        Personagem vencedor = batalha.lutar();

        System.out.println();
        System.out.println("Resultado final:");
        System.out.println("Vencedor: " + (vencedor != null ? vencedor.getNome() : "Nenhum"));
        estat.imprimirResumo();

        in.close();
    }

    private static int lerInt(Scanner in, int min, int max) {
        while (true) {
            try {
                String s = in.nextLine().trim();
                int v = Integer.parseInt(s);
                if (v < min || v > max) {
                    System.out.println("Valor inválido. Digite entre " + min + " e " + max + ":");
                } else return v;
            } catch (Exception e) {
                System.out.println("Entrada inválida. Digite um número:");
            }
        }
    }
}
