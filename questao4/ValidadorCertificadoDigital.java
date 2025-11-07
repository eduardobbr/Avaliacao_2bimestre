package questao4;

/**
 * Valida certificado digital (expiração/revogação simuladas).
 */
public class ValidadorCertificadoDigital extends ValidadorBase {

    public ValidadorCertificadoDigital() {
        super("ValidadorCertificadoDigital", 1000);
    }

    @Override
    protected boolean executarValidacao(NFeDocumento documento, ContextoValidacao contexto) {
        if (!documento.isCertificadoValido()) {
            contexto.registrarFalha(nome, "Certificado digital inválido.");
            return false;
        }
        System.out.println(nome + ": OK");
        return true;
    }
}
