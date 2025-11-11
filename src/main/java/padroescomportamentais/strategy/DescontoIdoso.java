package padroescomportamentais.strategy;

public class DescontoIdoso implements Desconto {
    public float calcularDesconto(float valor) {
        return valor * 0.85f; // 15% de desconto para idosos
    }
}
