//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArCondicionado arCondicionado = new ArCondicionado();
        Luz luz = new Luz();

        luz.ligar();
        luz.ligar();
        arCondicionado.ligar();
        arCondicionado.ligar();
        arCondicionado.desligar();

    }
}