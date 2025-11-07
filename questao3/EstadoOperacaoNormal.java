package questao3;

/**
 * Estado OPERACAO_NORMAL.
 */
public class EstadoOperacaoNormal implements EstadoUsina {

    @Override
    public String getNome() {
        return "OPERACAO_NORMAL";
    }

    @Override
    public void avaliar(UsinaContexto contexto) {
        if (contexto.isModoManutencao()) {
            contexto.setEstado(new EstadoManutencao());
            return;
        }

        // Regra: vai para ALERTA_AMARELO se temperatura > 300°C
        if (contexto.getTemperatura() > 300) {
            contexto.setEstado(new EstadoAlertaAmarelo());
        }
    }
}
