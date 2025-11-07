package questao4;

/**
 * Valida regras fiscais.
 * Só executa se não houver falhas anteriores (condicional).
 */
public class ValidadorRegrasFiscais extends ValidadorBase {

    public ValidadorRegrasFiscais() {
        super("ValidadorRegrasFiscais", 1500);
    }

    @Override
    protected boolean executarValidacao(NFeDocumento documento, ContextoValidacao contexto) {
        if (contexto.getFalhas() > 0) {
            System.out.println(nome + ": ignorado devido a falhas anteriores.");
            return true; // não conta como falha, apenas não executa
        }

        if (!documento.isImpostosCorretos()) {
            contexto.registrarFalha(nome, "Cálculo de impostos incorreto.");
            return false;
        }

        System.out.println(nome + ": OK");
        return true;
    }
}
