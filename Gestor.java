import java.util.ArrayList;
import java.util.Collections;

/**
 * Classe Gestor
 * @author Gustavo e João
 * @version 2.0
 */

public class Gestor {

    /**
     * Listas dinamicas que contem todos os socios, instrutores e atividades registados no ginasio
     */
    private ArrayList<Socio> socios;
    private ArrayList<Instrutor> instrutores;
    private ArrayList<Atividade> atividades;
    private ArrayList<Marcacao> marcacoes;

    /**
     * Construtor da classe Gestor
     * Inicia a lista dos socios, instrutores e atividades vazia
     */
    public Gestor(){
        socios = new ArrayList<>();
        instrutores = new ArrayList<>();
        atividades = new ArrayList<>();
        marcacoes = new ArrayList<>();
    }

    /**
     * Verifica se ja existe um socio registado com o numero indicado 
     * @param numeroSocio o valor a verificar se ja existe
     * @return true se o socio ja existir e false caso contrario
     */
    public boolean existeSocio(int numeroSocio) {
        for (Socio s : socios) {
            if (s.getNumeroSocio() == numeroSocio) {
                return true;
            }   
        }
        return false;
    }

    /**
     * Verifica se ja existe um instrutor registado com o nome indicado 
     * @param nomeInstrutor o nome a verificar se ja existe
     * @return true se o instrutor ja existir e false caso contrario
     */
    public boolean existeInstrutor(String nomeInstrutor) {
        for (Instrutor i : instrutores) {
            if (i.getNomeInstrutor().trim().equalsIgnoreCase(nomeInstrutor.trim())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Procura um socio na lista de socios pelo seu numero
     * @param numeroSocio numero do socio a procurar
     * @return o objeto socio correspondente se este for encontrado e null caso contrario
     */
    public Socio procurarSocio(int numeroSocio) {
        for (Socio s : this.socios) {
            if (s.getNumeroSocio() == numeroSocio) {
                return s;
            }
        }
        return null;
    }

    /**
     * Procura um instrutor na lista de instrutores pelo seu nome
     * @param nomeInstrutor nome do instrutor a procurar
     * @return o objeto instrutor correspondente se este for encontrado e null caso contrario
     */
    public Instrutor procurarInstrutor(String nomeInstrutor) {
        for (Instrutor i : this.instrutores) {
            if (i.getNomeInstrutor().trim().equalsIgnoreCase(nomeInstrutor.trim())) {
                return i;
            }
        }
        return null;
    }

    /**
     * Procura uma atividade na lista de atividades pelo seu nome
     * @param nomeAtividade nome da atividade a procurar
     * @return o objeto atividade correspondente se esta for encontrada e null caso contrario
     */
    public Atividade procurarAtividade(String nomeAtividade) {
        for (Atividade a : this.atividades) {
            if (a.getNomeAtividade().trim().equalsIgnoreCase(nomeAtividade.trim())) {
                return a;
            }
        }
        return null;
    }

    /**
     * Adiciona um novo socio a lista caso este seja valido
     * @param novoSocio o objeto da Classe Socio a adicionar
     * @return true se a insercao tiver sucesso e false caso contrario
     */
    public boolean adicionarSocio(Socio novoSocio) {
        if (novoSocio == null || existeSocio(novoSocio.getNumeroSocio())) {
            return false;
        }
        socios.add(novoSocio);
        return true;
    }

    /**
     * Adiciona um novo instrutor a lista caso este seja valido
     * @param novoInstrutor o objeto da Classe Instrutor a adicionar
     * @return true se a insercao tiver sucesso e false caso contrario
     */
    public boolean adicionarInstrutor(Instrutor novoInstrutor) {
        if (novoInstrutor == null || existeInstrutor(novoInstrutor.getNomeInstrutor())) {
            return false;
        }
        instrutores.add(novoInstrutor);
        return true;
    }

    /**
     * Adiciona uma nova atividade a lista caso esta seja valida
     * @param novaAtividade o objeto da Classe Atividade a adicionar
     * @return true se a insercao tiver sucesso e false caso contrario
     */
    public boolean adicionarAtividade(Atividade novaAtividade) {
        if (novaAtividade == null) {
            return false;
        }
        atividades.add(novaAtividade);
        return true;
    }

    /**
     * Adiciona uma nova marcacao a lista caso esta seja valida e haja vaga
     * @param m o objeto da Classe Marcacao a adicionar
     * @return true se a insercao tiver sucesso e false caso contrario
     */
    public boolean adicionarMarcacao(Marcacao m) {
        if (m == null) {
            return false;
        }

        Atividade a = m.getAtividade();
        int ocupacaoAtual = contarMarcacoesPorAtividade(a);

        if (ocupacaoAtual >= a.getCapacidadeMaxima()) {
            return false;
        }

        marcacoes.add(m);
        return true;
    }    
    
    /**
     * Conta o numero total de socios individuais e de empresa registados
     * @return um array de inteiros onde o indice 0 representa o numero de socios individuais e 1 representa os de empresa
     */
    public int[] contarSociosPorTipo() {
        int individuais = 0;
        int empresa = 0;

        for (Socio s : socios) {
            if (s.isIndividual()) {
                individuais++;
            }
            else {
                empresa++;
            }
        }
        return new int[] {individuais, empresa};
    }

    /**
     * Conta o numero total de Aulas de Grupo e SessoesPT registadas
     * @return um array de inteiros onde o indice 0 representa o numero de Aulas de Grupo e 1 representa o numero de SessoesPT
     */
    public int[] contarAtividadesPorTipo() {
        int aulasGrupo = 0;
        int sessoesPt = 0;

        for (Atividade a : atividades) {
            if (a.isAulaGrupo()) {
                aulasGrupo++;
            }
            else {
                sessoesPt++;
            }
        }
        return new int[] {aulasGrupo, sessoesPt};
    }

    /**
     * Conta quantas marcacoes ja estao associadas a uma determinada atividade
     * @param a atividade a verificar
     * @return numero de marcacoes existentes
     */
    public int contarMarcacoesPorAtividade(Atividade a) {
        int total = 0;
        for (Marcacao m : marcacoes) {
            if(m.getAtividade().equals(a)) {
                total++;
            }
        }
        return total;
    }

    /**
     * Calcula o total faturado pelo ginasio
     * @return soma de todos os precos finais das marcacoes registadas
     */
    public double calcularTotalFaturado() {
        double total = 0.0;
        for (Marcacao m : marcacoes) {
            total += m.getPrecoFinal();
        }
        return total;
    }

    /**
     * Calcula a faturacao separada por tipo de atividade (Aulas de Grupo e SessoesPT)
     * @return um array de doubles onde o indice 0 representa a faturacao das Aulas de Grupo e 1 representa a faturacao das SessoesPT
     */

    public double[] calcularFaturacaoPorCategoria() {
        double faturacaoAulasGrupo = 0.0;
        double faturacaoSessoesPT = 0.0;

        for (Marcacao m : marcacoes) {
            if(m.getAtividade().isAulaGrupo()) {
                faturacaoAulasGrupo += m.getPrecoFinal();
            } else {
                faturacaoSessoesPT += m.getPrecoFinal();
            }
        }
        return new double[] {faturacaoAulasGrupo, faturacaoSessoesPT};
    }

    /**
     * Calcula o valor total gasto e o valor total poupado por um socio
     * @param socio o socio a consultar
     * @return um array de doubles onde o indice 0 representa o valor gasto por um socio e 1 representa o valor poupado
     */
    public double[] calcularValoresSocio(Socio socio) { //fica  basicamente na mesma. A diferenca vem do getDesconto que funciona por polimorfismo
        double totalGasto = 0.0;
        double totalPoupado = 0.0;

        if (socio != null) {
            for (Marcacao m : marcacoes) {
                if (m.getSocio().getNumeroSocio() == socio.getNumeroSocio()) {
                    totalGasto += m.getPrecoFinal();
                    totalPoupado += m.getPoupanca();
                }
            }
        }

        return new double[] {totalGasto, totalPoupado};
    }

    /**
     * Determina o ou os socios que mais pouparam gracas aos descontos
     * @return lista com o ou os socio(s) mais poupado(s), ou lista vazia
     */
    public ArrayList<Socio> calcularSocioMaisPoupado() {
        ArrayList <Socio> maisPoupados = new ArrayList<>();

        if (socios.isEmpty() || marcacoes.isEmpty()) {
            return maisPoupados;
        }

        double maiorPoupanca = 0.0;
        for (Socio s : socios) {
            double poupanca = calcularValoresSocio(s)[1];
            if(poupanca > maiorPoupanca) {
                maiorPoupanca = poupanca;
            }
        }

        if (maiorPoupanca <= 0.0) {
            return maisPoupados;
        }

        for (Socio s : socios) {
            double poupanca = calcularValoresSocio(s)[1];
            if (poupanca == maiorPoupanca) {
                maisPoupados.add(s);
            }
        }

        return maisPoupados;
    }


    /**
     * Determina a ou as atividades com o maior numero de marcacoes associadas. Em caso de empate devolve todas as atividades que partilhem o maior numero de marcacoes
     * @return Uma lista com a ou as atividades mais populars, ou uma lista vazia caso nao existam marcacoes
     */
    public ArrayList<Atividade> calcularAtividadeMaisPopular() {
        ArrayList<Atividade> maisPopular = new ArrayList<>();

        if (atividades.isEmpty() || marcacoes.isEmpty()) {
            return maisPopular;
        }

        int maisMarcacoes = 0;
        int total;

        for (Atividade a : atividades) {
            total = contarMarcacoesPorAtividade(a);
            if (total > maisMarcacoes) {
                maisMarcacoes = total;
            }
        }

        for (Atividade a : atividades) {
            if(contarMarcacoesPorAtividade(a) == maisMarcacoes) {
                maisPopular.add(a);
            }
        }
        return maisPopular;
    }

    /**
     * Obtem uma copia da lista com todos os socios registados no ginasio
     * @return lista de socios
     */
    public ArrayList<Socio> getSocios() {
        return new ArrayList<>(socios);
    }

    /**
     * Obtem uma copia da lista com todos os instrutores registados no ginasio
     * @return lista de instrutores
     */
    public ArrayList<Instrutor> getInstrutores() {
        return new ArrayList<>(instrutores);
    }

    /**
     * Obtem a lista com todas as atividades registadas no ginasio
     * @return lista de atividades
     */
    public ArrayList<Atividade> getAtividades() {
        return new ArrayList<>(atividades);
    }

    /**
     * Obtem a lista com todas as marcacoes registadas no ginasio
     * @return lista de marcacoes
     */
    public ArrayList<Marcacao> getMarcacoes() {
        return new ArrayList<>(marcacoes);
    }

    /**
     * Obtem a lista com todas as marcacoes ordenadas por preco final
     * @return lista de marcacoes ordenadas
     */    
    public ArrayList<Marcacao> getMarcacoesOrdenadasPreco() {
        ArrayList<Marcacao> ordenadas = new ArrayList<>(marcacoes);
        Collections.sort(ordenadas);
        return ordenadas;
    }

    /**
     * Atualiza os totais gastos e poupados de todos os socios numa unica passagem pelas marcacoes
     */
    public void atualizarValoresSocios() {
        for (Socio s : socios) {
            s.limparValores();
        }
        for (Marcacao m : marcacoes) {
            m.getSocio().somarValores(m);
        }
    }

    /**
     * Repoe uma marcacao lida do ficheiro, ligando-a aos socios e atividades que ja estao em memoria
     * @param lida marcacao lida do ficheiro de objetos
     * @return true se a marcacao for adicionada, false se ja existir ou nao houver vaga
     */
    public boolean reporMarcacao(Marcacao lida) {
        Socio socio = procurarSocio(lida.getSocio().getNumeroSocio());
        if (socio == null) {
            socio = lida.getSocio();
            adicionarSocio(socio);
        }
        Atividade atividade = procurarAtividade(lida.getAtividade().getNomeAtividade());
        if (atividade == null) {
            atividade = lida.getAtividade();
            adicionarInstrutor(atividade.getInstrutor());
            adicionarAtividade(atividade);
        }
        for (Marcacao m : marcacoes) {
            if (m.getSocio() == socio && m.getAtividade() == atividade) {
                return false;
            }
        }
        return adicionarMarcacao(new Marcacao(socio, atividade, lida.getDataHora()));
    }
}
