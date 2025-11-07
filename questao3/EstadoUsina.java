package questao3;

/**
 * Interface do padrão State para representar o estado da usina.
 */
public interface EstadoUsina {

    String getNome();
    void avaliar(UsinaContexto contexto);
}
