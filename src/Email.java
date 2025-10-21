public class Email extends Notificacao{
        private String assunto;

        public Email(String destinatario, String mensagem, String assunto) {
            super(destinatario, mensagem);
            this.assunto = assunto;
        }

    public String getAssunto() {
        return assunto;
    }

    @Override
        public void enviar() {
            System.out.println("Enviando Email para: " + destinatario);
            System.out.println("Assunto: " + assunto);
            System.out.println("Corpo: "+ mensagem);
        }
}
