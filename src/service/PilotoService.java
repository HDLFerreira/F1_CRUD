package src.service;

import src.model.Piloto;
import src.persistence.ArquivoTexto;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PilotoService {
    private final ArrayList<Piloto> pilotos = new ArrayList<>();
    private static final String ARQUIVO = "dados/pilotos.txt";

    public PilotoService() {
        carregar();
    }

    public void cadastrarPiloto(Piloto piloto) {
        if (piloto == null) throw new IllegalArgumentException("Piloto inválido.");
        if (buscarPorNumero(piloto.getNumero()) != null)
            throw new IllegalArgumentException("Já existe um piloto com esse número.");
        pilotos.add(piloto);
        salvar();
    }

    public ArrayList<Piloto> listarPilotos() {
        return new ArrayList<>(pilotos);
    }

    public Piloto buscarPorNumero(int numero) {
        for (Piloto p : pilotos) if (p.getNumero() == numero) return p;
        return null;
    }

    public boolean editarPiloto(int numeroOriginal, Piloto atualizado) {
        Piloto existente = buscarPorNumero(numeroOriginal);
        if (existente == null) return false;
        Piloto conflito = buscarPorNumero(atualizado.getNumero());
        if (conflito != null && conflito != existente)
            throw new IllegalArgumentException("Já existe outro piloto com esse número.");
        existente.setNome(atualizado.getNome());
        existente.setNumero(atualizado.getNumero());
        existente.setNacionalidade(atualizado.getNacionalidade());
        existente.setEquipe(atualizado.getEquipe());
        existente.setAtivo(atualizado.isAtivo());
        salvar();
        return true;
    }

    public boolean deletarPiloto(int numero) {
        Piloto p = buscarPorNumero(numero);
        if (p == null) return false;
        pilotos.remove(p);
        salvar();
        return true;
    }

    private void salvar() {
        try {
            List<String> linhas = new ArrayList<>();
            for (Piloto p : pilotos) {
                linhas.add(ArquivoTexto.codificar(p.getNome()) + "|" + p.getNumero() + "|" +
                        ArquivoTexto.codificar(p.getNacionalidade()) + "|" +
                        ArquivoTexto.codificar(p.getEquipe()) + "|" + p.isAtivo());
            }
            ArquivoTexto.salvar(ARQUIVO, linhas);
        } catch (IOException e) {
            throw new RuntimeException("Não foi possível salvar pilotos: " + e.getMessage(), e);
        }
    }

    private void carregar() {
        try {
            for (String linha : ArquivoTexto.ler(ARQUIVO)) {
                if (linha.isBlank()) continue;
                try {
                    String[] c = ArquivoTexto.separar(linha, 5);
                    pilotos.add(new Piloto(ArquivoTexto.decodificar(c[0]), Integer.parseInt(c[1]),
                            ArquivoTexto.decodificar(c[2]), ArquivoTexto.decodificar(c[3]),
                            Boolean.parseBoolean(c[4])));
                } catch (RuntimeException e) {
                    System.err.println("Registro de piloto ignorado: " + linha);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Não foi possível carregar pilotos: " + e.getMessage(), e);
        }
    }
}
