public class PersonagemFactory {
    public enum Tipo { GUERREIRO, MAGO, ARQUEIRO }

    public static Personagem criar(Tipo tipo, String nome) {
        switch (tipo) {
            case GUERREIRO: return new Guerreiro(nome);
            case MAGO: return new Mago(nome);
            case ARQUEIRO: return new Arqueiro(nome);
            default: throw new IllegalArgumentException("Tipo desconhecido: " + tipo);
        }
    }
}
