package questao4;

public interface Validador {

    void definirProximo(Validador proximo);

    void processar(NFeDocumento documento, ContextoValidacao contexto);
}
