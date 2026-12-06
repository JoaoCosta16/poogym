/**
 * SocioEmpresa
 * @author Gustavo e João
 * @version 4.0
 */

public class SocioEmpresa extends Socio{
    private static final long serialVersionUID = 1L;

    /** NIF da empresa parceira */
    private int nifEmpresa;
    /** Nome da empresa parceira */
    private String nomeEmpresa;

    /**
     * Cria socio empresa
     * @param nomeSocio nome do socio
     * @param numeroSocio numero unico do socio
     * @param mailSocio e-mail do socio
     * @param nifEmpresa nif da empresa
     * @param nomeEmpresa nome da empresa
     */
    public SocioEmpresa(String nomeSocio, int numeroSocio, String mailSocio, int nifEmpresa, String nomeEmpresa){
        super(nomeSocio, numeroSocio, mailSocio);
        this.nifEmpresa = nifEmpresa;
        this.nomeEmpresa = nomeEmpresa;
    }

    /**
     * Obtem o NIF da empresa
     * @return NIF da empresa
     */
    public int getNifEmpresa() {
        return nifEmpresa;
    }
 
    /**
     * Obtem o nome da empresa
     * @return nome da empresa
     */
    public String getNomeEmpresa() {
        return nomeEmpresa;
    }
 
    /**
     * Calcula o desconto de um socio empresa
     * @return percentagem de desconto
     */
    @Override 
    public int getDesconto() {
        return 20;
    }

    /**
     * Indica se o socio e individual ou nao
     * @return true se for socio individual, false caso contrario
     */
    @Override
    public boolean isIndividual() {
        return false;
    }

    /**
     * Devolve a descricao socio empresa.
     * @return texto com os dados do socio e empresa
     */
    @Override 
    public String toString() {
        return "[Empresa] " + super.toString() + ", NIF: " + nifEmpresa + ", Empresa: " + nomeEmpresa;
    }
}