package questao3;

/**
 * Estado de MANUTENCAO.
 * Enquanto modoManutencao == true, sobrepõe os demais estados.
 */
public class EstadoManutencao implements EstadoUsina {

    @Override
    public String getNome() {
        return "MANUTENCAO";
    }

    @Override
    public void avaliar(UsinaContexto contexto) {
        // Se manutenção for desligada, volta para DESLIGADA como estado seguro.
        if (!contexto.isModoManutencao()) {
            contexto.setEstado(new EstadoDesligada());
        }
    }
}
