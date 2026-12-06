import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
 
/**
 * Representa a marcacao de um socio numa atividade, com os respetivos valores financeiros.
 * @author Gustavo e João
 * @version 4.0
 */
public class Marcacao implements Serializable, Comparable<Marcacao> {
    private static final long serialVersionUID = 1L;

    /** Socio que efetuou a marcacao */
    private Socio socio;
    /** Atividade marcada */
    private Atividade atividade;
    /** Data e hora da marcacao */
    private LocalDateTime dataHora;
    /** Preco base da atividade em euros */
    private double precoBase;
    /** Valor poupado gracas ao desconto em euros */
    private double poupanca;
    /** Preco final a pagar apos desconto em euros */
    private double precoFinal;
 
    /**
     * Cria uma marcacao e calcula a poupanca e o preco final.
     * @param socio socio que efetua a marcacao
     * @param atividade atividade marcada
     * @param dataHora data e hora da marcacao
     */
    public Marcacao(Socio socio, Atividade atividade, LocalDateTime dataHora) {
        this.socio = socio;
        this.atividade = atividade;
        this.dataHora = dataHora;
        this.precoBase = atividade.getCustoBase();
        this.poupanca = precoBase * socio.getDesconto() / 100;
        this.precoFinal = precoBase - poupanca;
    }
 
    /**
     * Obtem o socio da marcacao.
     * @return socio da marcacao
     */
    public Socio getSocio() {
        return socio;
    }
 
    /**
     * Obtem a atividade da marcacao.
     * @return atividade da marcacao
     */
    public Atividade getAtividade() {
        return atividade;
    }
 
    /**
     * Obtem a data e hora da marcacao.
     * @return data e hora da marcacao
     */
    public LocalDateTime getDataHora() {
        return dataHora;
    }
 
    /**
     * Obtem o preco base.
     * @return preco base em euros
     */
    public double getPrecoBase() {
        return precoBase;
    }
 
    /**
     * Obtem o valor poupado graças ao desconto.
     * @return poupanca em euros
     */
    public double getPoupanca() {
        return poupanca;
    }
 
    /**
     * Obtem o preco final apos desconto.
     * @return preco final em euros
     */
    public double getPrecoFinal() {
        return precoFinal;
    }
 
    /**
     * Compara duas marcacoes com base no preco final.
     * @param outraMarcacao marcacao a comparar
     * @return valor negativo, zero ou positivo se esta marcacao for menor, igual ou maior que a outra marcacao
     */
    @Override
    public int compareTo(Marcacao outraMarcacao) {
        return Double.compare(outraMarcacao.precoFinal, this.precoFinal);
    }

    /**
     * Devolve a descricao textual da marcacao.
     * @return texto com os dados da marcacao
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return "socio: " + socio.getNomeSocio() + " (" + socio.getNumeroSocio() + "), atividade: " + atividade.getNomeAtividade()
                + ", data: " + dataHora.format(formatter)
                + ", base: " + String.format("%.2f", precoBase)
                + " EUR, poupanca: " + String.format("%.2f", poupanca)
                + " EUR, final: " + String.format("%.2f", precoFinal) + " EUR";
    }
}