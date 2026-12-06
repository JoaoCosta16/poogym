import java.time.LocalDate;
/**
 * SocioIndividual
 * @author Gustavo e João
 * @version 2.0
 */

public class SocioIndividual extends Socio{
    private static final long serialVersionUID = 1L;

    /** Ano de nascimento do socio individual */
    private int anoNascimento;

    /**
     * Cria socio individual
     * @param nomeSocio nome do socio
     * @param numeroSocio numero unico do socio
     * @param mailSocio e-mail do socio
     * @param anoNascimento ano de nascimento do socio
     */
    public SocioIndividual(String nomeSocio, int numeroSocio, String mailSocio, int anoNascimento){
        super(nomeSocio, numeroSocio, mailSocio);
        this.anoNascimento = anoNascimento;
    }

     /**
     * Obtem o ano de nascimento
     * @return ano de nascimento
     */
     public int getAnoNascimento() {
        return anoNascimento;
    }
    
    /**
     * Calcula o desconto de um socio individual com base no ano de nascimento
     * @return percentagem de desconto
     */
    @Override
    public int getDesconto(){
        int idade = LocalDate.now().getYear() - anoNascimento;
        if (idade < 18) {
            return 10;
        }
        if (idade >= 65) {
            return 15;
        }
        return 0;
    }
   
    /**
     * Indica se o socio e individual ou nao
     * @return true se for socio individual, false caso contrario
     */
    @Override
    public boolean isIndividual() {
        return true;
    }

    /**
     * Devolve a descricao textual do socio individual
     * @return texto com os dados do socio
     */
    @Override
    public String toString() {
        return "[Individual] " + super.toString() + ", Ano de Nascimento: " + anoNascimento;
    }
}
