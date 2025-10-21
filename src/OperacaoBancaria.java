public abstract class OperacaoBancaria implements AcaoBancaria {

        public double valor;

    public OperacaoBancaria(double valor) {
        this.valor = valor;
    }

    public abstract void executar();
}
