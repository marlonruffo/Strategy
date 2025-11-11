package padroescomportamentais.strategy;

public class DescontoPromocional implements Desconto {
    public float calcularDesconto(float valor) {
        return valor * 0.8f; // 20% de desconto em promoção
    }
}
