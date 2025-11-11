package padroescomportamentais.strategy;

public class DescontoConvenio implements Desconto {
    public float calcularDesconto(float valor) {
        return valor * 0.9f; // 10% de desconto para convênio
    }
}
