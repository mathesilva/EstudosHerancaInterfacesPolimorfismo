public class ReservaVip extends Reserva{

    @Override
    public void reservar() {
        super.reservar();
        System.out.println("Reserva VIP confirmada com atendimento exclusivo\n");
    }
}
