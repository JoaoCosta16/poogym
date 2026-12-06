import java.io.Serializable;

/**
 * Classe Instrutor
 * @author Gustavo e João
 * @version 3.0
 */
public class Instrutor implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Nome do instrutor */
    private String nomeInstrutor;
    /** Genero do instrutor */
    private String generoInstrutor;
    /** Cursos e formacoes do instrutor */
    private String formacaoInstrutor;
 
    /**
     * Cria um instrutor
     * @param nomeInstrutor nome do instrutor
     * @param generoInstrutor genero do instrutor
     * @param formacaoInstrutor cursos e formacoes do instrutor
     */
    public Instrutor(String nomeInstrutor, String generoInstrutor, String formacaoInstrutor) {
        this.nomeInstrutor = nomeInstrutor;
        this.generoInstrutor = generoInstrutor;
        this.formacaoInstrutor = formacaoInstrutor;
    }
 
    /**
     * Obtem o nome do instrutor
     * @return nome do instrutor
     */
    public String getNomeInstrutor() {
        return nomeInstrutor;
    }
 
    /**
     * Obtem o genero do instrutor
     * @return genero do instrutor
     */
    public String getGeneroInstrutor() {
        return generoInstrutor;
    }
 
    /**
     * Obtem a formacao do instrutor
     * @return formacao do instrutor
     */
    public String getFormacaoInstrutor() {
        return formacaoInstrutor;
    }
}
