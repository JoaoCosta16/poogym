import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
 
/**
 * Representa uma atividade do ginasio com os dados comuns a aulas de grupo e sessoes de personal training
 * @author Gustavo e João
 * @version 3.0
 */
public abstract class Atividade implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Nome da atividade */
    private String nomeAtividade;
    /** Instrutor responsavel pela atividade */
    private Instrutor instrutor;
    /** Data e hora de inicio da atividade */
    private LocalDateTime inicio;
    /** Duracao da atividade em minutos */
    private int duracao;
    /** Custo base da atividade em euros */
    private double custoBase;
 
    /**
     * Cria uma atividade
     * @param nomeAtividade nome da atividade
     * @param instrutor instrutor responsavel
     * @param inicio data e hora de inicio
     * @param duracao duracao em minutos
     * @param custoBase custo base em euros
     */
    public Atividade(String nomeAtividade, Instrutor instrutor, LocalDateTime inicio, int duracao, double custoBase) {
        this.nomeAtividade = nomeAtividade;
        this.instrutor = instrutor;
        this.inicio = inicio;
        this.duracao = duracao;
        this.custoBase = custoBase;
    }
 
    /**
     * Obtem o nome da atividade
     * @return nome da atividade
     */
    public String getNomeAtividade() {
        return nomeAtividade;
    }
 
    /**
     * Obtem o instrutor.
     * @return instrutor 
     */
    public Instrutor getInstrutor() {
        return instrutor;
    }
 
    /**
     * Obtem a data e hora de inicio
     * @return data e hora de inicio
     */
    public LocalDateTime getInicio() {
        return inicio;
    }
 
    /**
     * Obtem a duracao em minutos
     * @return duracao em minutos
     */
    public int getDuracao() {
        return duracao;
    }
 
    /**
     * Obtem o custo base 
     * @return custo base 
     */
    public double getCustoBase() {
        return custoBase;
    }

    /**
     * Obtem a capacidade maxima da atividade
     * @return numero maximo de participantes
     */
    public abstract int getCapacidadeMaxima();
 
    /**
     * Indica se a atividade e uma aula de grupo (true) ou sessao de personal training (false).
     * @return true se for aula de grupo, false caso contrario
     */
    public abstract boolean isAulaGrupo();

    /**
     * Devolve a descricao da aula
     * @return texto com os dados da atividade
     */
    @Override 
    public String toString() {
        return "Nome: " + nomeAtividade + ", Instrutor: " + instrutor.getNomeInstrutor()
                + ", Inicio: " + inicio.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                + ", Duracao: " + duracao + " min, Custo base: " + String.format("%.2f", custoBase) + " EUR";
    }
}