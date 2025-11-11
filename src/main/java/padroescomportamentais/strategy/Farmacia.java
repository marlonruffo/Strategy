package padroescomportamentais.strategy;

public class Farmacia {
    private float valorFinal;

    public float getValorFinal() {
        return this.valorFinal;
    }

    public void aplicarDesconto(float valorCompra, Desconto desconto) {
        Compra compra = new Compra(valorCompra);
        this.valorFinal = compra.calcular(desconto);
    }
}
