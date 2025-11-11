package padroescomportamentais.strategy;

public class Compra {
    private float valor;

    public Compra(float valor) {
        this.valor = valor;
    }

    public float calcular(Desconto desconto) {
        return desconto.calcularDesconto(this.valor);
    }
}
