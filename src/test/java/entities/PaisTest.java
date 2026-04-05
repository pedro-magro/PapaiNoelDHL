package entities;

import org.entities.Cidade;
import org.entities.Estado;
import org.entities.Pais;
import org.exception.CapitalException;
import org.junit.jupiter.api.Test;

import java.security.InvalidParameterException;
import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.fail;

class PaisTest {

    @Test
    void deveCriarPaisComSucesso() throws CapitalException {
        Cidade capital = new Cidade("Capital", 1000, 50000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(capital);
        Set<Estado> estados = new HashSet<>();
        estados.add(criarEstado("Estado", cidades, capital));

        Pais pais = new Pais("Brasil", estados, capital);

        assertThat(pais.getNome()).isEqualTo("Brasil");
        assertThat(pais.getEstados()).hasSize(1);
    }

    @Test
    void naoDeveCriarPaisSemCapital() {
        Cidade cidade = new Cidade("Cidade", 1000, 50000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(cidade);
        Set<Estado> estados = new HashSet<>();
        estados.add(criarEstado("Estado", cidades, cidade));

        assertThatThrownBy(() -> new Pais("Pais", estados, null))
                .isInstanceOf(CapitalException.class);
    }

    @Test
    void naoDeveCriarPaisSemEstados() {
        Cidade capital = new Cidade("Capital", 1000, 50000);
        Set<Estado> estados = new HashSet<>();

        assertThatThrownBy(() -> new Pais("Pais", estados, capital))
                .isInstanceOf(InvalidParameterException.class);
    }

    @Test
    void naoDeveCriarPaisComCapitalForaDoPais() {
        Cidade capital = new Cidade("Capital", 1000, 50000);
        Cidade cidadeFora = new Cidade("CidadeFora", 500, 10000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(cidadeFora);
        Set<Estado> estados = new HashSet<>();
        estados.add(criarEstado("Estado", cidades, cidadeFora));

        assertThatThrownBy(() -> new Pais("Pais", estados, capital))
                .isInstanceOf(InvalidParameterException.class);
    }

    @Test
    void deveCalcularAreaTotal() {
        Cidade capital = new Cidade("Capital", 1000, 50000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(capital);
        Set<Estado> estados = new HashSet<>();
        estados.add(criarEstado("Estado1", cidades, capital));
        estados.add(criarEstado("Estado2", cidades, capital));

        try {
            Pais pais = new Pais("Pais", estados, capital);
            assertThat(pais.calcularArea()).isGreaterThan(0);
        } catch (CapitalException e) {
            fail("Não deveria lançar exceção");
        }
    }

    @Test
    void deveCalcularPopulacaoTotal() {
        Cidade capital = new Cidade("Capital", 1000, 50000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(capital);
        Set<Estado> estados = new HashSet<>();
        estados.add(criarEstado("Estado1", cidades, capital));
        estados.add(criarEstado("Estado2", cidades, capital));

        try {
            Pais pais = new Pais("Pais", estados, capital);
            assertThat(pais.calcularPopulacao()).isGreaterThan(0);
        } catch (CapitalException e) {
            fail("Não deveria lançar exceção");
        }
    }

    @Test
    void deveValidarCapital() throws CapitalException{
        Cidade capital = new Cidade("Capital", 1000, 50000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(capital);
        Set<Estado> estados = new HashSet<>();
        estados.add(criarEstado("Estado", cidades, capital));

        Pais pais = new Pais("Atlantis", estados, capital);

        assertThat(pais.CapitalValida(estados, capital)).isTrue();
    }

    @Test
    void deveInvalidarCapitalForaDoPais() throws CapitalException {
        Cidade capital = new Cidade("Capital", 1000, 50000);
        Cidade cidadeFora = new Cidade("CidadeFora", 500, 10000);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(cidadeFora);
        Set<Estado> estados = new HashSet<>();
        estados.add(criarEstado("Estado", cidades, cidadeFora));

        assertThatThrownBy( ()-> new Pais("Andromedra", estados, capital))
                .isInstanceOf(InvalidParameterException.class)
                .hasMessageContaining("Error:Capital deve ser um Estado ou cidade do Pais");
    }

    @Test
    void naoDeveCriarPaisComEstadosNulos() {
        Cidade capital = new Cidade("Capital", 1000, 50000);

        assertThatThrownBy(() -> new Pais("Pais", null, capital))
                .isInstanceOf(InvalidParameterException.class);
    }

    private Estado criarEstado(String nome, Set<Cidade> cidades, Cidade capital) {
        try {
            return new Estado(nome, cidades, capital);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
