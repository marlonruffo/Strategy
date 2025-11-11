package padroescomportamentais.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FarmaciaTest {

    @Test
    void deveAplicarDescontoConvenio() {
        Farmacia farmacia = new Farmacia();
        farmacia.aplicarDesconto(100.0f, new DescontoConvenio());
        assertEquals(90.0f, farmacia.getValorFinal());
    }

    @Test
    void deveAplicarDescontoIdoso() {
        Farmacia farmacia = new Farmacia();
        farmacia.aplicarDesconto(100.0f, new DescontoIdoso());
        assertEquals(85.0f, farmacia.getValorFinal());
    }

    @Test
    void deveAplicarDescontoPromocional() {
        Farmacia farmacia = new Farmacia();
        farmacia.aplicarDesconto(100.0f, new DescontoPromocional());
        assertEquals(80.0f, farmacia.getValorFinal());
    }

    @Test
    void naoDeveAplicarDescontoQuandoNaoHouver() {
        Farmacia farmacia = new Farmacia();
        farmacia.aplicarDesconto(100.0f, new SemDesconto());
        assertEquals(100.0f, farmacia.getValorFinal());
    }
}
