package entities;

import org.entities.Cidade;
import org.entities.Estado;
import org.exception.CapitalException;
import org.junit.jupiter.api.Test;

import java.security.InvalidParameterException;
import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.fail;

class EstadoTest {

    @Test
    void deveCriarEstadoComSucesso() throws CapitalException {
        Cidade capital = new Cidade("Capital", 1000, 50000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(capital);

        Estado estado = new Estado("São Paulo", cidades, capital);

        assertThat(estado.getNome()).isEqualTo("São Paulo");
        assertThat(estado.getCidades()).hasSize(1);
    }

    @Test
    void naoDeveCriarEstadoSemCapital() throws CapitalException {
        Set<Cidade> cidades = new HashSet<>();
        Cidade cidade = new Cidade("Cidade", 1000, 50000);
        cidades.add(cidade);

        assertThatThrownBy(() -> new Estado("Estado", cidades, null))
                .isInstanceOf(CapitalException.class)
                .hasMessageContaining("não é possivel ter um estado sem capital");
    }

    @Test
    void naoDeveCriarEstadoSemCidades() {
        Cidade capital = new Cidade("Capital", 1000, 50000);
        Set<Cidade> cidades = new HashSet<>();

        assertThatThrownBy(() -> new Estado("Estado", cidades, capital))
                .isInstanceOf(InvalidParameterException.class)
                .hasMessageContaining("não é possivel ter um estado sem cidades");
    }

    @Test
    void naoDeveCriarEstadoComCapitalForaDoEstado() {
        Cidade capital = new Cidade("Capital", 1000, 50000);
        Cidade cidadeFora = new Cidade("CidadeFora", 500, 10000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(cidadeFora);

        assertThatThrownBy(() -> new Estado("Estado", cidades, capital))
                .isInstanceOf(CapitalException.class)
                .hasMessageContaining("capital deve ser uma cidade de dentro do estado");
    }

    @Test
    void deveCalcularAreaTotal() {
        Cidade cidade1 = new Cidade("Cidade1", 1000, 50000);
        Cidade cidade2 = new Cidade("Cidade2", 2000, 60000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(cidade1);
        cidades.add(cidade2);

        try {
            Estado estado = new Estado("Estado", cidades, cidade1);
            assertThat(estado.calcularArea()).isEqualTo(3000);
        } catch (CapitalException e) {
            fail("Não deveria lançar exceção");
        }
    }

    @Test
    void deveCalcularPopulacaoTotal() {
        Cidade cidade1 = new Cidade("Cidade1", 1000, 50000);
        Cidade cidade2 = new Cidade("Cidade2", 2000, 60000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(cidade1);
        cidades.add(cidade2);

        try {
            Estado estado = new Estado("Estado", cidades, cidade1);
            assertThat(estado.calcularPopulacao()).isEqualTo(110000);
        } catch (CapitalException e) {
            fail("Não deveria lançar exceção");
        }
    }

    @Test
    void naoDeveCriarEstadoComCidadesNulas() {
        Cidade capital = new Cidade("Capital", 1000, 50000);

        assertThatThrownBy(() -> new Estado("Estado", null, capital))
                .isInstanceOf(InvalidParameterException.class)
                .hasMessageContaining("não é possivel ter um estado sem cidades");
    }
}
