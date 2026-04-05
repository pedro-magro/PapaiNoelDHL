package entities;

import org.entities.Cidade;
import org.junit.jupiter.api.Test;
import java.security.InvalidParameterException;
import static org.assertj.core.api.Assertions.*;

class CidadeTest {

    @Test
    void deveCriarCidadeComSucesso() {
        Cidade cidade = new Cidade("São Paulo", 1000, 5000000);

        assertThat(cidade.getNome()).isEqualTo("São Paulo");
        assertThat(cidade.getArea()).isEqualTo(1000);
        assertThat(cidade.getPopulacao()).isEqualTo(5000000);
    }

    @Test
    void naoDeveCriarCidadeComPopulacaoNegativa() {
        assertThatThrownBy(() -> new Cidade("Cidade", 1000, -1))
                .isInstanceOf(InvalidParameterException.class)
                .hasMessageContaining("area e população devem ser positivos");
    }

    @Test
    void naoDeveCriarCidadeComAreaNegativa() {
        assertThatThrownBy(() -> new Cidade("Cidade", -1, 1000))
                .isInstanceOf(InvalidParameterException.class)
                .hasMessageContaining("area e população devem ser positivos");
    }

    @Test
    void deveCalcularArea() {
        Cidade cidade = new Cidade("Cidade", 2000, 1000);

        assertThat(cidade.calcularArea()).isEqualTo(2000);
    }

    @Test
    void deveCalcularPopulacao() {
        Cidade cidade = new Cidade("Cidade", 2000, 5000);

        assertThat(cidade.calcularPopulacao()).isEqualTo(5000);
    }

    @Test
    void deveGerarCarrinhosEBonecasAleatorios() {
        Cidade cidade = new Cidade("Cidade", 1000, 100);

        assertThat(cidade.getCarrinhos()).isGreaterThanOrEqualTo(0);
        assertThat(cidade.getBonecas()).isGreaterThanOrEqualTo(0);
        assertThat(cidade.getCarrinhos()).isLessThanOrEqualTo(50);
        assertThat(cidade.getBonecas()).isLessThanOrEqualTo(50);
    }

    @Test
    void naoDeveLancarExcecaoQuandoAreaPositivaEmCalcularArea() {
        Cidade cidade = new Cidade("Cidade", 1000, 500);

        assertThatNoException().isThrownBy(cidade::calcularArea);
    }

    @Test
    void deveTerNomeNaoVazio(){
        assertThatThrownBy(() -> new Cidade("", 1000, 500))
                .isInstanceOf(InvalidParameterException.class)
                .hasMessageContaining("nome válido");
    }


}
