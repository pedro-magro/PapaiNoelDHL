package entities;

import org.exception.CapitalException;
import org.entities.Cidade;
import org.entities.Estado;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LocalidadeTest {

    @Test
    void deveCriarLocalidadeComNome() {
        // Cidade é uma implementação concreta de Localidade
        Cidade cidade = new Cidade("Cidade Teste", 1000, 5000);

        assertThat(cidade.getNome()).isEqualTo("Cidade Teste");
    }

    @Test
    void devePermitirGetArea() {
        Cidade cidade = new Cidade("Cidade", 1000, 5000);

        assertThat(cidade.getArea()).isEqualTo(1000);
    }

    @Test
    void devePermitirSetArea() {
        Cidade cidade = new Cidade("Cidade", 1000, 5000);

        cidade.setArea(2000);

        assertThat(cidade.getArea()).isEqualTo(2000);
    }

    @Test
    void devePermitirGetPopulacao() {
        Cidade cidade = new Cidade("Cidade", 1000, 5000);

        assertThat(cidade.getPopulacao()).isEqualTo(5000);
    }

    @Test
    void devePermitirSetPopulacao() {
        Cidade cidade = new Cidade("Cidade", 1000, 5000);

        cidade.setPopulacao(8000);

        assertThat(cidade.getPopulacao()).isEqualTo(8000);
    }

    @Test
    void construtorPadraoDeveGerarNome() {
        try{
            Cidade cidade = new Cidade("Cidade", 1000, 5000);

            cidade.setPopulacao(8000);

            Set<Cidade> cidades = new HashSet<>();
            cidades.add(cidade);

            // Estado herda de Localidade e tem construtor padrão
            Estado estado = new Estado("Estadao",cidades,cidade);

            assertEquals("Estadao", estado.getNome() );
        }
        catch(CapitalException e){
            fail("Não deveria lançar exceção");
        }

    }
}
