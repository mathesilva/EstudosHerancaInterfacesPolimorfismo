public abstract class Midia {
    protected String nome;
    protected int anoDePublicacao;

    public Midia(String nome, int anoDePublicacao) {
        this.nome = nome;
        this.anoDePublicacao = anoDePublicacao;
    }

    public String getNome() {
        return nome;
    }
    public int getAnoDePublicacao() {
        return anoDePublicacao;
    }

    public String gerarCodigo(){
        return "LIB-"+ nome.substring(0,3) + anoDePublicacao;
    }


    public abstract void exibirInfo();
}
