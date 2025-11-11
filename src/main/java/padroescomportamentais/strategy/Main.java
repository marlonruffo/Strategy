package padroescomportamentais.strategy;

public class Main {
    public static void main(String[] args) {
        Farmacia farmacia = new Farmacia();

        farmacia.aplicarDesconto(100f, new DescontoConvenio());
        System.out.println("Compra com convênio: R$" + farmacia.getValorFinal());

        farmacia.aplicarDesconto(100f, new DescontoIdoso());
        System.out.println("Compra para idoso: R$" + farmacia.getValorFinal());

        farmacia.aplicarDesconto(100f, new DescontoPromocional());
        System.out.println("Compra promocional: R$" + farmacia.getValorFinal());

        farmacia.aplicarDesconto(100f, new SemDesconto());
        System.out.println("Compra sem desconto: R$" + farmacia.getValorFinal());
    }
}
