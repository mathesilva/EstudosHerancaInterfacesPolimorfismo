public class CartaoCredito extends Pagamento{
    public  CartaoCredito(double valor) {
        super(valor);
    }


    @Override
    public void confirmarPagamento(){
        double valorTaxa = getValor() * 3/100;
        System.out.printf("Pagamento via Cartão de Crédito de R$ : %.2f confirmado (Taxa : %.2f)\n",getValor(), valorTaxa);
    }
}
