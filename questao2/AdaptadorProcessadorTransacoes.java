package questao2;

import java.util.HashMap;

/**
 * Adaptador entre a interface moderna e o sistema bancário legado.
 * Padrão: Adapter.
 */
public class AdaptadorProcessadorTransacoes implements ProcessadorTransacoes {

    private SistemaBancarioLegado sistemaLegado;

    public AdaptadorProcessadorTransacoes(SistemaBancarioLegado sistemaLegado) {
        this.sistemaLegado = sistemaLegado;
    }

    @Override
    public RespostaTransacaoModerna autorizar(String cartao, double valor, String moeda) {
        // Converte chamada moderna para formato do legado
        HashMap<String, Object> parametros = converterParaLegado(cartao, valor, moeda);

        HashMap<String, Object> respostaLegado = sistemaLegado.processarTransacao(parametros);

        // Converte resposta do legado para formato moderno
        return converterRespostaLegado(respostaLegado);
    }

    /**
     * Converte os dados modernos para o HashMap esperado pelo legado.
     * Inclui campo obrigatório "canal" exigido pelo sistema legado.
     */
    public HashMap<String, Object> converterParaLegado(String cartao, double valor, String moeda) {
        HashMap<String, Object> mapa = new HashMap<>();
        mapa.put("numeroCartao", cartao);
        mapa.put("valor", valor);
        mapa.put("codigoMoeda", converterMoedaParaCodigo(moeda));

        // Campo obrigatório do legado não existente na interface moderna
        mapa.put("canal", "SISTEMA_WEB"); // valor padrão definido pelo adaptador

        return mapa;
    }

    /**
     * Converte a resposta do legado para o objeto moderno.
     */
    public RespostaTransacaoModerna converterRespostaLegado(HashMap<String, Object> respostaLegado) {
        String status = (String) respostaLegado.get("status");
        String mensagem = (String) respostaLegado.getOrDefault("mensagem", "Sem mensagem do legado.");
        String codigoAutorizacao = (String) respostaLegado.get("codigoAutorizacao");

        boolean aprovada = "APROVADO".equalsIgnoreCase(status);

        return new RespostaTransacaoModerna(aprovada, codigoAutorizacao, mensagem);
    }

    /**
     * Converte código de moeda em texto para o código numérico exigido pelo legado.
     */
    private int converterMoedaParaCodigo(String moeda) {
        if (moeda == null) return 0;

        String m = moeda.toUpperCase();

        switch (m) {
            case "USD":
                return 1;
            case "EUR":
                return 2;
            case "BRL":
                return 3;
            default:
                // Retorno 0 para moeda não suportada (poderia tratar de outra forma)
                return 0;
        }
    }
}
