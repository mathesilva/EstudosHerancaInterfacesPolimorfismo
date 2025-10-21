public class Reserva {
        public String data;
        public int quantidadeDePessoas;

        public void reservar(){
            System.out.println("Reserva realizada com sucesso!");
        }

        public void reservar(String data){
            System.out.printf("Reserva feita para o dia %s \n", data);
        }

        public void reservar(String data, int quantidadeDePessoas){
            System.out.printf("Reserva feita para o dia %s para %d pessoas\n", data,quantidadeDePessoas);
        }
}
