package questao4;

/**
 * Demonstra a cadeia de validação com condicional, circuit breaker e rollback.
 */
public class Questao4 {

    public static void main(String[] args) {

        // Cadeia de validadores
        Validador v1 = new ValidadorSchemaXML();
        Validador v2 = new ValidadorCertificadoDigital();
        Validador v3 = new ValidadorRegrasFiscais();
        Validador v4 = new ValidadorBancoDados();
        Validador v5 = new ValidadorSefaz();

        v1.definirProximo(v2);
        v2.definirProximo(v3);
        v3.definirProximo(v4);
        v4.definirProximo(v5);

        // Cenário 1: tudo OK
        System.out.println("=== CENÁRIO 1: SUCESSO ===");
        NFeDocumento docOk = new NFeDocumento(
                "<nfe>...</nfe>",
                "123",
                true,   // certificado válido
                true,   // impostos corretos
                false,  // não existe no banco
                true    // SEFAZ disponível
        );
        ContextoValidacao contexto1 = new ContextoValidacao();
        v1.processar(docOk, contexto1);
        System.out.println("Registrado no banco? " + docOk.isRegistradoNoBanco());
        System.out.println();

        // Cenário 2: falha na SEFAZ após inserir no banco -> rollback
        System.out.println("=== CENÁRIO 2: FALHA SEFAZ + ROLLBACK ===");
        NFeDocumento docFalhaSefaz = new NFeDocumento(
                "<nfe>...</nfe>",
                "124",
                true,
                true,
                false,
                false  // SEFAZ indisponível
        );
        ContextoValidacao contexto2 = new ContextoValidacao();
        v1.processar(docFalhaSefaz, contexto2);
        System.out.println("Registrado no banco após cadeia? " + docFalhaSefaz.isRegistradoNoBanco());
        System.out.println();

        // Cenário 3: vários erros para disparar circuit breaker
        System.out.println("=== CENÁRIO 3: CIRCUIT BREAKER ===");
        NFeDocumento docRuim = new NFeDocumento(
                "XML_INVALIDO",
                "125",
                false,
                false,
                true,
                false
        );
        ContextoValidacao contexto3 = new ContextoValidacao();
        v1.processar(docRuim, contexto3);
    }
}
