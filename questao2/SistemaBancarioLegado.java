package questao2;

import java.util.HashMap;

/**
 * Simula o sistema bancário legado com interface antiga.
 */
public class SistemaBancarioLegado {

    /**
     * Espera um HashMap com campos:
     * - "numeroCartao" (String)
     * - "valor" (Double)
     * - "codigoMoeda" (Integer) -> USD=1, EUR=2, BRL=3
     * - "canal" (String) -> campo obrigatório no legado
     */
    public HashMap<String, Object> processarTransacao(HashMap<String, Object> parametros) {
        HashMap<String, Object> resposta = new HashMap<>();

        // Validação simples de exemplo
        if (!parametros.containsKey("canal")) {
            resposta.put("status", "ERRO");
            resposta.put("mensagem", "Canal obrigatório não informado.");
            return resposta;
        }

        String cartao = (String) parametros.get("numeroCartao");
        Double valor = (Double) parametros.get("valor");
        Integer codigoMoeda = (Integer) parametros.get("codigoMoeda");

        if (cartao == null || valor == null || codigoMoeda == null) {
            resposta.put("status", "ERRO");
            resposta.put("mensagem", "Parâmetros inválidos.");
            return resposta;
        }

        if (valor <= 0) {
            resposta.put("status", "NEGADO");
            resposta.put("mensagem", "Valor inválido.");
        } else {
            resposta.put("status", "APROVADO");
            resposta.put("codigoAutorizacao", "AUT-" + System.currentTimeMillis());
            resposta.put("mensagem", "Transação aprovada no legado.");
        }

        return resposta;
    }
}
