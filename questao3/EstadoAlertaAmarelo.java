package questao3;

/**
 * Estado ALERTA_AMARELO.
 * Exemplo de transição bidirecional com OPERACAO_NORMAL.
 */
public class EstadoAlertaAmarelo implements EstadoUsina {

    @Override
    public String getNome() {
        return "ALERTA_AMARELO";
    }

    @Override
    public void avaliar(UsinaContexto contexto) {
        if (contexto.isModoManutencao()) {
            contexto.setEstado(new EstadoManutencao());
            return;
        }

        // Se temperatura voltar a <= 300, volta para operação normal (bidirecional)
        if (contexto.getTemperatura() <= 300) {
            contexto.setEstado(new EstadoOperacaoNormal());
            return;
        }

        // Regra: ALERTA_AMARELO -> ALERTA_VERMELHO se > 400°C por mais de 30s
        if (contexto.isTemperaturaAcima400Por30s()) {
            contexto.setEstado(new EstadoAlertaVermelho());
        }
    }
}
