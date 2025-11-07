package questao2;

/**
 * Interface moderna para processamento de transações.
 */
public interface ProcessadorTransacoes {

    RespostaTransacaoModerna autorizar(String cartao, double valor, String moeda);
}
