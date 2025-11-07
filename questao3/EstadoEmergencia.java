package questao3;

/**
 * Estado EMERGENCIA.
 * Só pode ser atingido a partir de ALERTA_VERMELHO (regra garantida nos estados).
 */
public class EstadoEmergencia implements EstadoUsina {

    @Override
    public String getNome() {
        return "EMERGENCIA";
    }

    @Override
    public void avaliar(UsinaContexto contexto) {
        // Não permite voltar para estados normais.
    }
}
