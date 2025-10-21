public class Revista extends Midia{
        private int edicao;

        public Revista(String nome, int anoDePublicacao, int edicao){
            super(nome, anoDePublicacao);
            this.edicao = edicao;
        }

    public int getEdicao() {
        return edicao;
    }

    @Override
    public void exibirInfo(){
        System.out.println("Código: " + gerarCodigo() +" | " + "Revista: " + getNome() + "Autor: " + getEdicao());
    }
}
