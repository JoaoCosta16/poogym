import java.time.LocalDateTime;

/**
 * Representa uma sessao de personal training com um nivel de treino
 * @author Gustavo e João
 * @version 4.0
 */
public class SessaoPT extends Atividade {
    private static final long serialVersionUID = 1L;
    /** Nivel de treino da sessao de personal training */
    private String nivelTreino;

    /**
     * Cria uma sessao de personal training
     * @param nomeAtividade nome da sessao
     * @param instrutor instrutor responsavel
     * @param inicio data e hora de inicio
     * @param duracao duracao em minutos
     * @param nivelTreino Iniciação, Intermédio ou Avançado
     */
    public SessaoPT(String nomeAtividade, Instrutor instrutor, LocalDateTime inicio, int duracao, String nivelTreino) {
        super(nomeAtividade, instrutor, inicio, duracao, calcularCustoBase(nivelTreino));
        this.nivelTreino = nivelTreino;
    }

    /**
     * Devolve o nivel treino
     * @return nivel de treino
     */
    public String getNivelTreino() {
        return nivelTreino;
    }

    /**
     * Devolve a capacidade maxima de uma sessao de personal training (1 participante).
     * @return 1
     */
    @Override
    public int getCapacidadeMaxima() {
        return 1;
    }

    /**
     * Indica que esta atividade nao e uma aula de grupo.
     * @return false
     */
    @Override
    public boolean isAulaGrupo() {
        return false;
    }

     /**
     * Devolve o valor de cada aula
     * @return custo base
     */
    private static double calcularCustoBase(String nivelTreino) {
        if (nivelTreino.equalsIgnoreCase("Iniciacao")) {
            return 18.00;
        }
        if (nivelTreino.equalsIgnoreCase("Intermedio")) {
            return 22.00;
        }
        if (nivelTreino.equalsIgnoreCase("Avancado")) {
            return 28.00;
        }
        return 0.0;
    }

    /**
     * Devolve a descricao da sessaopt
     * @return texto com os dados da sessao
     */
    @Override
    public String toString() {
        return "[Sessao PT] " + super.toString() + ", Nivel: " + nivelTreino;
    }
}