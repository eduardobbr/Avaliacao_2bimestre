package questao4;

/**
 * Implementa o encadeamento e o controle básico (timeout, falhas, circuito).
 */
public abstract class ValidadorBase implements Validador {

    protected Validador proximo;
    protected String nome;
    protected long timeoutMs;

    public ValidadorBase(String nome, long timeoutMs) {
        this.nome = nome;
        this.timeoutMs = timeoutMs;
    }

    @Override
    public void definirProximo(Validador proximo) {
        this.proximo = proximo;
    }

    @Override
    public void processar(NFeDocumento documento, ContextoValidacao contexto) {
        if (contexto.isCircuitBreakerAtivo()) {
            System.out.println("Circuit breaker ativo. Encerrando em: " + nome);
            return;
        }

        long inicio = System.currentTimeMillis();
        boolean ok = executarValidacao(documento, contexto);
        long duracao = System.currentTimeMillis() - inicio;

        if (duracao > timeoutMs) {
            ok = false;
            contexto.registrarFalha(nome, "Timeout no validador.");
        }

        if (!ok) {
            // Pode disparar rollback de banco se já houve inserção
            if (contexto.isInsercaoBancoRealizada()) {
                contexto.executarRollbackBanco(documento);
            }
        }

        if (proximo != null && !contexto.isCircuitBreakerAtivo()) {
            proximo.processar(documento, contexto);
        }
    }

    /**
     * Retorna true se passou na validação, false se falhou.
     */
    protected abstract boolean executarValidacao(NFeDocumento documento, ContextoValidacao contexto);
}
