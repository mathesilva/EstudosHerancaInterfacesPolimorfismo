public class Livro extends Midia{
        private String autor;

        public Livro(String nome, int anoDePublicacao, String autor) {
            super(nome, anoDePublicacao);
            this.autor = autor;
        }

    public String getAutor() {
        return autor;
    }

    @Override
        public void exibirInfo(){
            System.out.println("Código: " + gerarCodigo() +" | " + "Livro: " + getNome() + " Autor: " + getAutor());
        }
}
