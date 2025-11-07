package questao4;

/**
 * Representa um documento fiscal eletrônico simplificado.
 */
public class NFeDocumento {

    private String xmlConteudo;
    private String numeroNFe;

    private boolean certificadoValido;
    private boolean impostosCorretos;
    private boolean numeroJaExistente;
    private boolean sefazDisponivel;

    private boolean registradoNoBanco; // usado pelo validador de banco

    public NFeDocumento(String xmlConteudo,
                        String numeroNFe,
                        boolean certificadoValido,
                        boolean impostosCorretos,
                        boolean numeroJaExistente,
                        boolean sefazDisponivel) {
        this.xmlConteudo = xmlConteudo;
        this.numeroNFe = numeroNFe;
        this.certificadoValido = certificadoValido;
        this.impostosCorretos = impostosCorretos;
        this.numeroJaExistente = numeroJaExistente;
        this.sefazDisponivel = sefazDisponivel;
    }

    public String getXmlConteudo() {
        return xmlConteudo;
    }

    public String getNumeroNFe() {
        return numeroNFe;
    }

    public boolean isCertificadoValido() {
        return certificadoValido;
    }

    public boolean isImpostosCorretos() {
        return impostosCorretos;
    }

    public boolean isNumeroJaExistente() {
        return numeroJaExistente;
    }

    public boolean isSefazDisponivel() {
        return sefazDisponivel;
    }

    public boolean isRegistradoNoBanco() {
        return registradoNoBanco;
    }

    public void setRegistradoNoBanco(boolean registradoNoBanco) {
        this.registradoNoBanco = registradoNoBanco;
    }
}
