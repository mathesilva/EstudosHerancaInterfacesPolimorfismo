public class Ebook extends Midia{
        private String formato;

        public  Ebook(String nome, int anoDePublicacao,String formato) {
            super(nome, anoDePublicacao);
            this.formato = formato;
        }

    public String getFormato() {
        return formato;
    }

    @Override
    public void exibirInfo(){
        System.out.println("Código: " + gerarCodigo() +" | " + "Ebook: " + getNome() + "Formato: " + getFormato());
    }
}
