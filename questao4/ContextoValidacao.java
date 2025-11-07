package questao4;

/**
 * Mantém estado da cadeia de validação (falhas, circuit breaker, rollback).
 */
public class ContextoValidacao {

    private int falhas;
    private boolean circuitBreakerAtivo;
    private boolean insercaoBancoRealizada;

    public void registrarFalha(String nomeValidador, String mensagem) {
        falhas++;
        System.out.println("Falha em " + nomeValidador + ": " + mensagem);

        if (falhas >= 3 && !circuitBreakerAtivo) {
            circuitBreakerAtivo = true;
            System.out.println("Circuit breaker ativado após " + falhas + " falhas.");
        }
    }

    public int getFalhas() {
        return falhas;
    }

    public boolean isCircuitBreakerAtivo() {
        return circuitBreakerAtivo;
    }

    public void marcarInsercaoBanco() {
        insercaoBancoRealizada = true;
    }

    public boolean isInsercaoBancoRealizada() {
        return insercaoBancoRealizada;
    }

    /**
     * Rollback simples da inserção no "banco de dados".
     */
    public void executarRollbackBanco(NFeDocumento doc) {
        if (insercaoBancoRealizada && doc.isRegistradoNoBanco()) {
            System.out.println("Rollback: removendo registro da NF-e no banco de dados.");
            doc.setRegistradoNoBanco(false);
            insercaoBancoRealizada = false;
        }
    }
}
