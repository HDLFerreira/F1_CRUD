package src.model;

public class Piloto {
    private String nome;
    private int numero;
    private String nacionalidade;
    private String equipe;
    private boolean ativo;

    public Piloto(String nome, int numero, String nacionalidade, String equipe, boolean ativo) {
        this.nome = nome;
        this.numero = numero;
        this.nacionalidade = nacionalidade;
        this.equipe = equipe;
        this.ativo = ativo;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }
    public String getNacionalidade() { return nacionalidade; }
    public void setNacionalidade(String nacionalidade) { this.nacionalidade = nacionalidade; }
    public String getEquipe() { return equipe; }
    public void setEquipe(String equipe) { this.equipe = equipe; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}
