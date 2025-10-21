public class Relatorio implements Imprimivel {
    public String titulo;
    public String conteudo;

        public Relatorio(String titulo, String conteudo) {
            this.titulo = titulo;
            this.conteudo = conteudo;
        }


    @Override
    public void imprimir() {
        System.out.println("Titulo: " + titulo +"\nConteudo: " + conteudo);
    }
}
