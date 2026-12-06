import java.io.Serializable;

/**
 * Socio
 * @author Gustavo e João
 * @version 2.0
 */

public abstract class Socio implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Nome do socio */
    private String nomeSocio;
    /** Numero unico do socio */
    private int numeroSocio;
    /** Endereco de e-mail do socio */
    private String mailSocio;
    /** Total gasto acumulado pelo socio em euros */
    private double totalGasto;
    /** Total poupado acumulado pelo socio em euros */
    private double totalPoupado;
    
    /**
     * Construtor da classe Socio
     * @param nomeSocio nome do socio
     * @param numeroSocio numero unico do socio
     * @param mailSocio e-mail do socio
     */

    public Socio(String nomeSocio,int numeroSocio,String mailSocio){
        this.nomeSocio = nomeSocio;
        this.numeroSocio = numeroSocio;
        this.mailSocio = mailSocio;
    }

     /**
     * Obtem o nome do socio
     * @return nome do socio
     */
    public String getNomeSocio() {
        return nomeSocio;
    }
 
    /**
     * Obtem o numero do socio
     * @return numero do socio
     */
    public int getNumeroSocio() {
        return numeroSocio;
    }
 
    /**
     * Obtem o e-mail do socio
     * @return e-mail do socio
     */
    public String getMailSocio() {
        return mailSocio;
    }
 
    /**
     * Obtem o desconto do socio
     * @return desconto em percentagem
     */
    public abstract int getDesconto();

    /**
     * Indica se o socio e individual ou nao
     * @return true se for socio individual, false caso contrario
     */
    public abstract boolean isIndividual();
 
    /**
     * Devolve a descricao do socio
     * @return texto com os dados do socio
     */
    @Override 
    public String toString() {
        return "Nome: " + nomeSocio + ", Numero: " + numeroSocio + ", Mail: " + mailSocio + ", Tipo: " + (isIndividual() ? "Individual" : "Empresa") + ", Desconto: " + getDesconto() + "%";
    }

    /**
     * Coloca a zero os totais gastos e poupados do socio
     */
    public void limparValores() {
        totalGasto = 0.0;
        totalPoupado = 0.0;
    }

    /**
     * Soma os valores de uma marcacao aos totais do socio
     * @param marcacao marcacao deste socio
     */
    public void somarValores(Marcacao marcacao) {
        totalGasto += marcacao.getPrecoFinal();
        totalPoupado += marcacao.getPoupanca();
    }

    /**
     * Obtem o total gasto calculado em atualizarValoresSocios
     * @return total gasto em euros
     */
    public double getTotalGasto() {
        return totalGasto;
    }

    /**
     * Obtem o total poupado calculado em atualizarValoresSocios
     * @return total poupado em euros
     */
    public double getTotalPoupado() {
        return totalPoupado;
    }
}
