package src.service;

import src.model.Equipe;
import src.persistence.ArquivoTexto;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EquipeService {
    private final ArrayList<Equipe> equipes = new ArrayList<>();
    private static final String ARQUIVO = "dados/equipes.txt";

    public EquipeService() {
        carregar();
    }

    public void cadastrarEquipe(Equipe equipe) {
        if (equipe == null) throw new IllegalArgumentException("Equipe inválida.");
        if (buscarPorNome(equipe.getNome()) != null)
            throw new IllegalArgumentException("Já existe uma equipe com esse nome.");
        equipes.add(equipe);
        salvar();
    }

    public ArrayList<Equipe> listarEquipes() {
        return new ArrayList<>(equipes);
    }

    public Equipe buscarPorNome(String nome) {
        for (Equipe e : equipes)
            if (e.getNome().equalsIgnoreCase(nome.trim())) return e;
        return null;
    }

    public boolean editarEquipe(String nomeOriginal, Equipe atualizada) {
        Equipe existente = buscarPorNome(nomeOriginal);
        if (existente == null) return false;
        Equipe conflito = buscarPorNome(atualizada.getNome());
        if (conflito != null && conflito != existente)
            throw new IllegalArgumentException("Já existe outra equipe com esse nome.");
        existente.setNome(atualizada.getNome());
        existente.setPais(atualizada.getPais());
        existente.setChefe(atualizada.getChefe());
        existente.setAnoFundacao(atualizada.getAnoFundacao());
        existente.setTitulos(atualizada.getTitulos());
        salvar();
        return true;
    }

    public boolean deletarEquipe(String nome) {
        Equipe e = buscarPorNome(nome);
        if (e == null) return false;
        equipes.remove(e);
        salvar();
        return true;
    }

    private void salvar() {
        try {
            List<String> linhas = new ArrayList<>();
            for (Equipe e : equipes) {
                linhas.add(ArquivoTexto.codificar(e.getNome()) + "|" +
                        ArquivoTexto.codificar(e.getPais()) + "|" +
                        ArquivoTexto.codificar(e.getChefe()) + "|" +
                        e.getAnoFundacao() + "|" + e.getTitulos());
            }
            ArquivoTexto.salvar(ARQUIVO, linhas);
        } catch (IOException e) {
            throw new RuntimeException("Não foi possível salvar equipes: " + e.getMessage(), e);
        }
    }

    private void carregar() {
        try {
            for (String linha : ArquivoTexto.ler(ARQUIVO)) {
                if (linha.isBlank()) continue;
                try {
                    String[] c = ArquivoTexto.separar(linha, 5);
                    equipes.add(new Equipe(ArquivoTexto.decodificar(c[0]),
                            ArquivoTexto.decodificar(c[1]), ArquivoTexto.decodificar(c[2]),
                            Integer.parseInt(c[3]), Integer.parseInt(c[4])));
                } catch (RuntimeException e) {
                    System.err.println("Registro de equipe ignorado: " + linha);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Não foi possível carregar equipes: " + e.getMessage(), e);
        }
    }
}
