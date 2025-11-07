package questao4;

/**
 * Consulta situação da NF-e na SEFAZ.
 * Só executa se não houver falhas anteriores.
 */
public class ValidadorSefaz extends ValidadorBase {

    public ValidadorSefaz() {
        super("ValidadorSefaz", 2000);
    }

    @Override
    protected boolean executarValidacao(NFeDocumento documento, ContextoValidacao contexto) {
        if (contexto.getFalhas() > 0) {
            System.out.println(nome + ": ignorado devido a falhas anteriores.");
            return true;
        }

        if (!documento.isSefazDisponivel()) {
            contexto.registrarFalha(nome, "Falha na consulta SEFAZ.");
            return false;
        }

        System.out.println(nome + ": consulta SEFAZ OK");
        return true;
    }
}
