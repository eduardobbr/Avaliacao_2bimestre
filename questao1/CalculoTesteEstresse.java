package questao1;

/**
 * Cálculo simplificado de Teste de Estresse.
 */
public class CalculoTesteEstresse implements EstrategiaRisco {

    @Override
    public String calcular(ContextoRisco contexto) {
        // Simula um choque de 25% na carteira
        double choque = 0.25;
        double resultado = contexto.getValorCarteira() * (1 - choque);
        return "[Teste de Estresse] Valor após cenário de choque (simplificado): "
                + String.format("%.2f", resultado);
    }
}
