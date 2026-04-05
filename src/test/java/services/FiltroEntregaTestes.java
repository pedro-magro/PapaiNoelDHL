package services;

import entities.*;
import org.entities.Cidade;
import org.entities.Continente;
import org.entities.Estado;
import org.entities.Pais;
import org.exception.CapitalException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.services.FiltroEntrega;

import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class FiltroEntregaTestes {

    private FiltroEntrega filtro;

    @BeforeEach
    public void setup() {
        filtro = new FiltroEntrega();
    }

    private Cidade criarCidadeValida(String nome, int populacao) {
        // População 100, precisamos > 50 brinquedos
        Cidade c = new Cidade(nome, 100, populacao);
        c.setBonecas(populacao); // Força validade
        c.setCarrinhos(populacao);
        return c;
    }

    private Cidade criarCidadeInvalida(String nome, int populacao) {
        // População 100, precisamos <= 50 brinquedos
        Cidade c = new Cidade(nome, 100, populacao);
        c.setBonecas(0); // Força invalidade
        c.setCarrinhos(0);
        return c;
    }

    @Test
    public void deveManterContinenteComCidadesValidas() throws CapitalException {
        // Setup
        Cidade capital = criarCidadeValida("Capital", 100);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(capital);

        Estado estado = new Estado("Estado", cidades, capital);
        Set<Estado> estados = new HashSet<>();
        estados.add(estado);

        Pais pais = new Pais("Pais", estados, capital);
        Set<Pais> paises = new HashSet<>();
        paises.add(pais);

        Continente continente = new Continente("Continente", paises);
        Set<Continente> continentes = new HashSet<>();
        continentes.add(continente);

        // Action
        Set<Continente> resultado = filtro.filtrarEntrega(continentes);

        // Assert
        assertThat(resultado).hasSize(1);
    }

    @Test
    public void deveFiltrarContinenteComCidadeInvalida() throws CapitalException {
        // Setup
        Cidade capitalInvalida = criarCidadeInvalida("CapitalInvalida", 100);
        Set<Cidade> cidades = new HashSet<>();
        cidades.add(capitalInvalida);

        Estado estado = new Estado("Estado", cidades, capitalInvalida);
        Set<Estado> estados = new HashSet<>();
        estados.add(estado);

        Pais pais = new Pais("Pais", estados, capitalInvalida);
        Set<Pais> paises = new HashSet<>();
        paises.add(pais);

        Continente continente = new Continente("Continente", paises);
        Set<Continente> continentes = new HashSet<>();
        continentes.add(continente);

        // Action
        Set<Continente> resultado = filtro.filtrarEntrega(continentes);

        // Assert
        assertThat(resultado).isEmpty();
    }
}
