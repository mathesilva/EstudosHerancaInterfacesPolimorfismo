public class Boleto extends Pagamento{
    public Boleto(double valor) {
        super(valor);
    }

    @Override
    public void confirmarPagamento(){
        double valorTaxa = getValor() * 1/100;
        System.out.printf("Pagamento via Boleto de R$ : %.2f confirmado (Taxa : %.2f)\n",getValor(), valorTaxa);
    }


}
