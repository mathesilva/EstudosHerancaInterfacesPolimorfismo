public class Luz implements Controlave{
    public boolean ligado = false;
    @Override
    public void ligar() {
        if(!ligado){
            ligado = true;
            System.out.println("Luz ligada");
        } else if (ligado = true){
            System.out.println("Luz ja esta ligada");
        }
    }

    @Override
    public void desligar() {
        if(ligado){
            ligado = false;
            System.out.println("Luz desligado");
        }else if (ligado == true){
            System.out.println("Luz ja esta desligado");
        }
    }
}
