package questao1;

/**
 * Demonstra a troca dinâmica dos algoritmos de risco.
 */
public class Questao1 {

    public static void main(String[] args) {

        ContextoRisco contexto = new ContextoRisco(
                1_000_000.00,
                0.15,
                0.10,
                200_000.00
        );

        CalculadoraRisco calculadora = new CalculadoraRisco(new CalculoValorEmRisco());
        System.out.println(calculadora.processar(contexto));

        calculadora.definirEstrategia(new CalculoPerdaEsperada());
        System.out.println(calculadora.processar(contexto));

        calculadora.definirEstrategia(new CalculoTesteEstresse());
        System.out.println(calculadora.processar(contexto));
    }
}
