package questao4;

/**
 * Valida o XML contra o schema (simulado).
 */
public class ValidadorSchemaXML extends ValidadorBase {

    public ValidadorSchemaXML() {
        super("ValidadorSchemaXML", 1000);
    }

    @Override
    protected boolean executarValidacao(NFeDocumento documento, ContextoValidacao contexto) {
        String xml = documento.getXmlConteudo();
        if (xml == null || !xml.contains("<nfe")) {
            contexto.registrarFalha(nome, "XML inválido ou não segue o schema.");
            return false;
        }
        System.out.println(nome + ": OK");
        return true;
    }
}
