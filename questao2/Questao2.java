package questao2;

/**
 * Demonstra o uso do adaptador entre interface moderna e legado.
 */
public class Questao2 {

    public static void main(String[] args) {

        SistemaBancarioLegado sistemaLegado = new SistemaBancarioLegado();
        ProcessadorTransacoes processador = new AdaptadorProcessadorTransacoes(sistemaLegado);

        // Chamada usando a interface moderna
        RespostaTransacaoModerna resposta1 = processador.autorizar("4111111111111111", 500.0, "BRL");
        System.out.println(resposta1);

        // Exemplo com valor inválido
        RespostaTransacaoModerna resposta2 = processador.autorizar("4111111111111111", -10.0, "USD");
        System.out.println(resposta2);
    }
}
