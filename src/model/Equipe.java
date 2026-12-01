package src.model;

public class Equipe {
    private String nome;
    private String pais;
    private String chefe;
    private int anoFundacao;
    private int titulos;

    public Equipe(String nome, String pais, String chefe, int anoFundacao, int titulos) {
        this.nome = nome;
        this.pais = pais;
        this.chefe = chefe;
        this.anoFundacao = anoFundacao;
        this.titulos = titulos;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public String getChefe() { return chefe; }
    public void setChefe(String chefe) { this.chefe = chefe; }
    public int getAnoFundacao() { return anoFundacao; }
    public void setAnoFundacao(int anoFundacao) { this.anoFundacao = anoFundacao; }
    public int getTitulos() { return titulos; }
    public void setTitulos(int titulos) { this.titulos = titulos; }
}
