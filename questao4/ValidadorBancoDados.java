package questao4;

/**
 * Valida duplicidade e simula inserção no banco.
 * Se validadores seguintes falharem, será feito rollback.
 */
public class ValidadorBancoDados extends ValidadorBase {

    public ValidadorBancoDados() {
        super("ValidadorBancoDados", 1500);
    }

    @Override
    protected boolean executarValidacao(NFeDocumento documento, ContextoValidacao contexto) {
        if (contexto.getFalhas() > 0) {
            System.out.println(nome + ": ignorado devido a falhas anteriores.");
            return true;
        }

        if (documento.isNumeroJaExistente()) {
            contexto.registrarFalha(nome, "Número da NF-e já existe no banco.");
            return false;
        }

        // Simula inserção no banco
        documento.setRegistradoNoBanco(true);
        contexto.marcarInsercaoBanco();
        System.out.println(nome + ": inserção realizada no banco.");
        return true;
    }
}
