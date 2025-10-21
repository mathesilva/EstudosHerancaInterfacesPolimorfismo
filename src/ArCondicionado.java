public class ArCondicionado implements Controlave{
    public boolean ligado = false;
    @Override
    public void ligar() {
        if(!ligado){
            ligado = true;
            System.out.println("Ar ligado");
        } else if (ligado == true){
            System.out.println("Ar ja esta ligado");
        }
    }
    @Override
    public void desligar() {
        if(ligado){
            ligado = false;
            System.out.println("Ar desligado");
        }else if (ligado){
            System.out.println("Ar ja esta desligado");
        }
    }
}
