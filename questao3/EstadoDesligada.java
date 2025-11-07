package questao3;

/**
 * Estado DESLIGADA.
 */
public class EstadoDesligada implements EstadoUsina {

    @Override
    public String getNome() {
        return "DESLIGADA";
    }

    @Override
    public void avaliar(UsinaContexto contexto) {
        if (contexto.isModoManutencao()) {
            contexto.setEstado(new EstadoManutencao());
        } else if (contexto.getTemperatura() > 0) {
            // Simples: se o sistema for ligado (temperatura > 0), entra em operação normal
            contexto.setEstado(new EstadoOperacaoNormal());
        }
    }
}
