package questao1;

/**
 * Usa uma estratégia de cálculo de risco.
 */
public class CalculadoraRisco {

    private EstrategiaRisco estrategiaRisco;

    public CalculadoraRisco(EstrategiaRisco estrategiaRisco) {
        this.estrategiaRisco = estrategiaRisco;
    }

    /**
     * Permite trocar o algoritmo em tempo de execução.
     */
    public void definirEstrategia(EstrategiaRisco novaEstrategia) {
        this.estrategiaRisco = novaEstrategia;
    }

    public String processar(ContextoRisco contexto) {
        if (estrategiaRisco == null) {
            return "Nenhuma estratégia definida.";
        }
        return estrategiaRisco.calcular(contexto);
    }
}
