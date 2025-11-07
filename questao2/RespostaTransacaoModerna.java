package questao2;

/**
 * Representa a resposta em formato moderno.
 */
public class RespostaTransacaoModerna {

    private boolean aprovada;
    private String codigoAutorizacao;
    private String mensagem;

    public RespostaTransacaoModerna(boolean aprovada, String codigoAutorizacao, String mensagem) {
        this.aprovada = aprovada;
        this.codigoAutorizacao = codigoAutorizacao;
        this.mensagem = mensagem;
    }

    public boolean isAprovada() {
        return aprovada;
    }

    public String getCodigoAutorizacao() {
        return codigoAutorizacao;
    }

    public String getMensagem() {
        return mensagem;
    }

    @Override
    public String toString() {
        return "RespostaTransacaoModerna{" +
                "aprovada=" + aprovada +
                ", codigoAutorizacao='" + codigoAutorizacao + '\'' +
                ", mensagem='" + mensagem + '\'' +
                '}';
    }
}
