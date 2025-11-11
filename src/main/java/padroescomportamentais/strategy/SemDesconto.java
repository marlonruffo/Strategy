package padroescomportamentais.strategy;

public class SemDesconto implements Desconto {
    public float calcularDesconto(float valor) {
        return valor; // Nenhum desconto aplicado
    }
}
