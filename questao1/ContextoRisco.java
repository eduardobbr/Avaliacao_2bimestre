package questao1;

/**
 * Representa o contexto financeiro usado nos cálculos de risco.
 */
public class ContextoRisco {

    private double valorCarteira;
    private double volatilidade;
    private double taxaJuros;
    private double perdaMaximaAceitavel;

    public ContextoRisco(double valorCarteira, double volatilidade, double taxaJuros, double perdaMaximaAceitavel) {
        this.valorCarteira = valorCarteira;
        this.volatilidade = volatilidade;
        this.taxaJuros = taxaJuros;
        this.perdaMaximaAceitavel = perdaMaximaAceitavel;
    }

    public double getValorCarteira() {
        return valorCarteira;
    }

    public double getVolatilidade() {
        return volatilidade;
    }

    public double getTaxaJuros() {
        return taxaJuros;
    }

    public double getPerdaMaximaAceitavel() {
        return perdaMaximaAceitavel;
    }
}
