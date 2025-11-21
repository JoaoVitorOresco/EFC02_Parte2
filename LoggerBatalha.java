public class LoggerBatalha implements Observador {
    @Override
    public void aoNotificar(String evento) {
        System.out.println("[LOG] " + evento);
    }
}
