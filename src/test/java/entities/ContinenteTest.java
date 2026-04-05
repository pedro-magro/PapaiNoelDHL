package entities;

import org.entities.Cidade;
import org.entities.Continente;
import org.entities.Estado;
import org.entities.Pais;
import org.exception.CapitalException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.security.InvalidParameterException;
import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ContinenteTest {

    @Test
    void deveCriarContinenteComSucesso() {
        Set<Estado> estados = new HashSet<>();
        Cidade capital = new Cidade("Capital", 100, 1000);
        estados.add(criarEstado("Estado", capital));
        Set<Pais> paises = new HashSet<>();
        paises.add(criarPais("Brasil", estados, capital));

        Continente continente = new Continente("América", paises);

        assertThat(continente.getNome()).isEqualTo("América");
        assertThat(continente.getPaises()).hasSize(1);
    }

    @Test
    void naoDeveCriarContinenteSemPaises() {
        Set<Pais> paises = new HashSet<>();

        assertThatThrownBy(() -> new Continente("Continente", paises))
                .isInstanceOf(InvalidParameterException.class)
                .hasMessageContaining("continente deve ter paises");
    }

    @Test
    void naoDeveCriarContinenteComPaisesNulo() {
        assertThatThrownBy(() -> new Continente("Continente", null))
                .isInstanceOf(InvalidParameterException.class)
                .hasMessageContaining("continente deve ter paises");
    }

    @Test
    void deveCalcularAreaTotal() {
        Cidade capital = new Cidade("Capital", 100, 1000);
        Set<Estado> estados1 = new HashSet<>();
        estados1.add(criarEstado("Estado1", capital));
        Set<Estado> estados2 = new HashSet<>();
        estados2.add(criarEstado("Estado2", capital));

        Set<Pais> paises = new HashSet<>();
        paises.add(criarPais("Pais1", estados1, capital));
        paises.add(criarPais("Pais2", estados2, capital));

        Continente continente = new Continente("Continente", paises);

        assertThat(continente.calcularArea()).isGreaterThan(0);
    }

    @Test
    void deveCalcularPopulacaoTotal() {
        Cidade capital = new Cidade("Capital", 100, 1000);
        Set<Estado> estados1 = new HashSet<>();
        estados1.add(criarEstado("Estado1", capital));
        Set<Estado> estados2 = new HashSet<>();
        estados2.add(criarEstado("Estado2", capital));

        Set<Pais> paises = new HashSet<>();
        paises.add(criarPais("Pais1", estados1, capital));
        paises.add(criarPais("Pais2", estados2, capital));

        Continente continente = new Continente("Continente", paises);

        assertThat(continente.calcularPopulacao()).isGreaterThan(0);
    }

    @Test
    void deveVerificarSeContemPais() {
        Cidade capital = new Cidade("Capital", 100, 1000);
        Set<Estado> estados = new HashSet<>();
        estados.add(criarEstado("Estado", capital));
        Pais pais = criarPais("Brasil", estados, capital);

        Set<Pais> paises = new HashSet<>();
        paises.add(pais);
        Continente continente = new Continente("América", paises);

        assertThat(continente.contemPais(pais)).isTrue();
    }

    private Estado criarEstado(String nome, Cidade capital) {
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(capital);
        try {
            return new Estado(nome, cidades, capital);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Pais criarPais(String nome, Set<Estado> estados, Cidade capital) {
        try {
            return new Pais(nome, estados, capital);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void deveCalcularDensidadeValida(){
        Cidade cidade = new Cidade("Cidade", 100, 1000);
        Continente continente = new Continente("Continente", Set.of(criarPais("Pais", Set.of(criarEstado("Estado", cidade)), cidade)));

        assertThat(continente.calcularDensidade()).isGreaterThan(0);
        assertEquals(10, continente.calcularDensidade());
    }
}
