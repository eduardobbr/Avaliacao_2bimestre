package questao1;

/**
 * Cálculo simplificado de Valor em Risco (VaR).
 */
public class CalculoValorEmRisco implements EstrategiaRisco {

    @Override
    public String calcular(ContextoRisco contexto) {
        // Cálculo dummy apenas para simulação
        double resultado = contexto.getValorCarteira() * contexto.getVolatilidade() * 0.9;
        return "[Valor em Risco] Risco estimado (simplificado): " + String.format("%.2f", resultado);
    }
}
