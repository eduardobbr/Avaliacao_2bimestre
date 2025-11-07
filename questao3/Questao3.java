package questao3;

/**
 * Demonstra o fluxo de estados da usina.
 */
public class Questao3 {

    public static void main(String[] args) {

        UsinaContexto usina = new UsinaContexto();
        System.out.println("Estado inicial: " + usina.getEstadoAtual().getNome());

        // Liga a usina (temperatura > 0)
        usina.definirLeituras(100, 10, 1, false, false, false);
        System.out.println("Estado atual: " + usina.getEstadoAtual().getNome());

        // Sobe temperatura > 300 -> ALERTA_AMARELO
        usina.definirLeituras(320, 10, 1, false, false, false);
        System.out.println("Estado atual: " + usina.getEstadoAtual().getNome());

        // Temperatura > 400 por mais de 30s -> ALERTA_VERMELHO
        usina.definirLeituras(410, 10, 1, false, true, false);
        System.out.println("Estado atual: " + usina.getEstadoAtual().getNome());

        // Falha no sistema de resfriamento -> EMERGENCIA
        usina.definirLeituras(420, 10, 1, true, true, false);
        System.out.println("Estado atual: " + usina.getEstadoAtual().getNome());

        // Tenta mexer depois da emergência (não sai de EMERGENCIA)
        usina.definirLeituras(200, 10, 1, false, false, false);
        System.out.println("Estado atual após tentativa de normalizar: " + usina.getEstadoAtual().getNome());

        // Demonstra modo manutenção (em outro fluxo, antes da emergência faria override)
        UsinaContexto usina2 = new UsinaContexto();
        usina2.definirLeituras(100, 10, 1, false, false, true); // entra em MANUTENCAO
        System.out.println("Usina 2 estado: " + usina2.getEstadoAtual().getNome());
        usina2.definirLeituras(350, 10, 1, false, false, true); // continua MANUTENCAO
        System.out.println("Usina 2 estado: " + usina2.getEstadoAtual().getNome());
        usina2.definirLeituras(0, 10, 1, false, false, false); // sai manutenção -> DESLIGADA
        System.out.println("Usina 2 estado: " + usina2.getEstadoAtual().getNome());
    }
}
