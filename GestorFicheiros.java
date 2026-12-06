import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Responsavel pela leitura e escrita dos ficheiros de socios, instrutores, atividades e marcacoes
 * @author Gustavo e João
 * @version 2.0
 */
public class GestorFicheiros {
    private static final String FICHEIRO_SOCIOS = "socios.txt";
    private static final String FICHEIRO_INSTRUTORES = "instrutores.txt";
    private static final String FICHEIRO_ATIVIDADES = "atividades.txt";
    private static final String FICHEIRO_MARCACOES = "marcacoes.obj";

    private Gestor gestor;
    private ArrayList<String> erros;
    private boolean falhaMarcacoes;

    /**
     * Cria o gestor de ficheiros
     * @param gestor gestor que recebe e fornece os dados
     */
    public GestorFicheiros(Gestor gestor) {
        this.gestor = gestor;
        this.erros = new ArrayList<>();
        this.falhaMarcacoes = false;
    }

    /**
     * Carrega socios, instrutores, atividades e marcacoes, pela ordem que as dependencias exigem
     * @return lista de erros encontrados durante a leitura
     */
    public ArrayList<String> carregarTudo() {
        erros.clear();
        carregarSocios();
        carregarInstrutores();
        carregarAtividades();
        carregarMarcacoes();
        return new ArrayList<>(erros);
    }

    /**
     * Guarda as marcacoes no ficheiro de objetos, substituindo o existente
     * @throws IOException se a escrita falhar ou se o ficheiro existente nao tiver sido lido
     */
    public void guardarMarcacoes() throws IOException {
        if (falhaMarcacoes) {
            throw new IOException("o ficheiro existente nao foi lido e nao sera substituido");
        }
        try (ObjectOutputStream saida = new ObjectOutputStream(new FileOutputStream(FICHEIRO_MARCACOES))) {
            saida.writeObject(gestor.getMarcacoes());
        }
    }

    private ArrayList<String> lerLinhas(String nomeFicheiro) {
        ArrayList<String> linhas = new ArrayList<>();
        File ficheiro = new File(nomeFicheiro);
        if (!ficheiro.exists()) {
            return linhas;
        }
        try (BufferedReader leitor = new BufferedReader(new FileReader(ficheiro))) {
            String linha = leitor.readLine();
            while (linha != null) {
                linhas.add(linha.trim());
                linha = leitor.readLine();
            }
        } catch (IOException e) {
            erros.add("Erro a ler " + nomeFicheiro + ": " + e.getMessage());
        }
        return linhas;
    }

    private void carregarSocios() {
        ArrayList<String> linhas = lerLinhas(FICHEIRO_SOCIOS);
        for (int i = 0; i < linhas.size(); i++) {
            if (linhas.get(i).isEmpty()) {
                continue;
            }
            String[] partes = linhas.get(i).split(";");
            try {
                String tipo = partes[0].trim();
                if (tipo.equalsIgnoreCase("INDIVIDUAL") && partes.length == 5) {
                    String nome = partes[1].trim();
                    int numero = Integer.parseInt(partes[2].trim());
                    String email = partes[3].trim();
                    int anoNascimento = Integer.parseInt(partes[4].trim());
                    gestor.adicionarSocio(new SocioIndividual(nome, numero, email, anoNascimento));
                } else if (tipo.equalsIgnoreCase("EMPRESA") && partes.length == 6) {
                    String nome = partes[1].trim();
                    int numero = Integer.parseInt(partes[2].trim());
                    String email = partes[3].trim();
                    int nif = Integer.parseInt(partes[4].trim());
                    String nomeEmpresa = partes[5].trim();
                    gestor.adicionarSocio(new SocioEmpresa(nome, numero, email, nif, nomeEmpresa));
                } else {
                    erros.add(FICHEIRO_SOCIOS + " linha " + (i + 1) + ": tipo de socio ou numero de campos invalido");
                }
            } catch (NumberFormatException e) {
                erros.add(FICHEIRO_SOCIOS + " linha " + (i + 1) + ": numero invalido");
            }
        }
    }

    private void carregarInstrutores() {
        ArrayList<String> linhas = lerLinhas(FICHEIRO_INSTRUTORES);
        for (int i = 0; i < linhas.size(); i++) {
            if (linhas.get(i).isEmpty()) {
                continue;
            }
            String[] partes = linhas.get(i).split(";");
            if (partes.length != 3) {
                erros.add(FICHEIRO_INSTRUTORES + " linha " + (i + 1) + ": numero de campos invalido");
                continue;
            }
            gestor.adicionarInstrutor(new Instrutor(partes[0].trim(), partes[1].trim(), partes[2].trim()));
        }
    }

    private void carregarAtividades() {
        ArrayList<String> linhas = lerLinhas(FICHEIRO_ATIVIDADES);
        for (int i = 0; i < linhas.size(); i++) {
            if (linhas.get(i).isEmpty()) {
                continue;
            }
            try {
                Atividade atividade = criarAtividade(linhas.get(i).split(";"));
                if (gestor.procurarAtividade(atividade.getNomeAtividade()) == null) {
                    gestor.adicionarAtividade(atividade);
                }
            } catch (NumberFormatException e) {
                erros.add(FICHEIRO_ATIVIDADES + " linha " + (i + 1) + ": numero invalido");
            } catch (DateTimeException e) {
                erros.add(FICHEIRO_ATIVIDADES + " linha " + (i + 1) + ": data invalida");
            } catch (IllegalArgumentException e) {
                erros.add(FICHEIRO_ATIVIDADES + " linha " + (i + 1) + ": " + e.getMessage());
            }
        }
    }

    private Atividade criarAtividade(String[] partes) {
        if (partes.length < 6) {
            throw new IllegalArgumentException("faltam campos");
        }
        String tipo = partes[0].trim();
        Instrutor instrutor = gestor.procurarInstrutor(partes[2]);
        if (instrutor == null) {
            throw new IllegalArgumentException("instrutor inexistente: " + partes[2].trim());
        }
        LocalDateTime inicio = LocalDateTime.parse(partes[3].trim());
        int duracao = Integer.parseInt(partes[4].trim());
        if (tipo.equalsIgnoreCase("GRUPO") && partes.length == 7) {
            return new AulaGrupo(partes[1].trim(), instrutor, inicio, duracao, partes[5].trim(), Integer.parseInt(partes[6].trim()));
        }
        if (tipo.equalsIgnoreCase("PT") && partes.length == 6) {
            return new SessaoPT(partes[1].trim(), instrutor, inicio, duracao, partes[5].trim());
        }
        throw new IllegalArgumentException("tipo de atividade ou numero de campos invalido");
    }

    @SuppressWarnings("unchecked")
    private void carregarMarcacoes() {
        File ficheiro = new File(FICHEIRO_MARCACOES);
        if (!ficheiro.exists()) {
            return;
        }
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ficheiro))) {
            ArrayList<Marcacao> lidas = (ArrayList<Marcacao>) entrada.readObject();
            for (Marcacao m : lidas) {
                gestor.reporMarcacao(m);
            }
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            registarFalha(e.getMessage());
        }
    }

    private void registarFalha(String motivo) {
        falhaMarcacoes = true;
        erros.add("Erro a ler " + FICHEIRO_MARCACOES + ": " + motivo);
    }
}
