package questao1;

/**
 * Define o contrato para os algoritmos de cálculo de risco.
 * Padrão Strategy: permite trocar o algoritmo em tempo de execução.
 */
public interface EstrategiaRisco {
    String calcular(ContextoRisco contexto);
}
