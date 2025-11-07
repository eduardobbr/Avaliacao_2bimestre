package questao1;

/**
 * Cálculo simplificado de Perda Esperada em cenários extremos.
 */
public class CalculoPerdaEsperada implements EstrategiaRisco {

    @Override
    public String calcular(ContextoRisco contexto) {
        double resultado = contexto.getValorCarteira() * contexto.getVolatilidade() * 1.2;
        return "[Perda Esperada] Perda em cenários extremos (simplificado): "
                + String.format("%.2f", resultado);
    }
}
