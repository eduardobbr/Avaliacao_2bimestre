package questao3;

/**
 * Contexto que mantém o estado atual e as leituras da usina.
 */
public class UsinaContexto {

    private EstadoUsina estadoAtual;

    private double temperatura;
    private double pressao;
    private double radiacao;
    private boolean falhaResfriamento;
    private boolean temperaturaAcima400Por30s;
    private boolean modoManutencao;

    public UsinaContexto() {
        // Começa desligada
        this.estadoAtual = new EstadoDesligada();
    }

    public void definirLeituras(double temperatura,
                                double pressao,
                                double radiacao,
                                boolean falhaResfriamento,
                                boolean temperaturaAcima400Por30s,
                                boolean modoManutencao) {

        this.temperatura = temperatura;
        this.pressao = pressao;
        this.radiacao = radiacao;
        this.falhaResfriamento = falhaResfriamento;
        this.temperaturaAcima400Por30s = temperaturaAcima400Por30s;
        this.modoManutencao = modoManutencao;

        // Sempre que atualiza leituras, o estado atual decide o próximo passo
        estadoAtual.avaliar(this);
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getPressao() {
        return pressao;
    }

    public double getRadiacao() {
        return radiacao;
    }

    public boolean isFalhaResfriamento() {
        return falhaResfriamento;
    }

    public boolean isTemperaturaAcima400Por30s() {
        return temperaturaAcima400Por30s;
    }

    public boolean isModoManutencao() {
        return modoManutencao;
    }

    public EstadoUsina getEstadoAtual() {
        return estadoAtual;
    }

    public void setEstado(EstadoUsina novoEstado) {
        // Evita transições redundantes
        if (!estadoAtual.getNome().equals(novoEstado.getNome())) {
            System.out.println("Transição de estado: " +
                    estadoAtual.getNome() + " -> " + novoEstado.getNome());
            this.estadoAtual = novoEstado;
        }
    }
}
