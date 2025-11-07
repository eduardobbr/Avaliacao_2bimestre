package questao3;

/**
 * Estado ALERTA_VERMELHO.
 */
public class EstadoAlertaVermelho implements EstadoUsina {

    @Override
    public String getNome() {
        return "ALERTA_VERMELHO";
    }

    @Override
    public void avaliar(UsinaContexto contexto) {
        if (contexto.isModoManutencao()) {
            contexto.setEstado(new EstadoManutencao());
            return;
        }

        // Regra: ALERTA_VERMELHO -> EMERGENCIA se falha de resfriamento
        if (contexto.isFalhaResfriamento()) {
            contexto.setEstado(new EstadoEmergencia());
            return;
        }

        // Se condições melhoram (exemplo simples), pode voltar para ALERTA_AMARELO (bidirecional)
        if (contexto.getTemperatura() <= 400 && !contexto.isFalhaResfriamento()) {
            contexto.setEstado(new EstadoAlertaAmarelo());
        }
    }
}
