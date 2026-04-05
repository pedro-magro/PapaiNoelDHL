package org.services;


import org.entities.Cidade;
import org.entities.Continente;
import org.entities.Estado;
import org.entities.Pais;
import org.exception.CapitalException;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class FiltroEntrega{

    public Set<Continente> filtrarEntrega(Set<Continente> continentes){
        return continentes.stream()
                .map(this::continenteValido)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toSet());
    }

    public void relatorio(Set<Continente> continentes){
        continentes.forEach(c -> {
            System.out.println("Continente: " + c.getNome());
            System.out.println("Area: " + c.getArea() + "m2");
            System.out.println("População: " + c.getPopulacao());
            System.out.println("Densidade: " + c.calcularDensidade() + " hab/m2");
            c.getPaises().forEach(p -> {
                System.out.println("\tPais: " + p.getNome());
                p.getEstados().forEach(estado -> {
                    System.out.println("\t\tEstado: " + estado.getNome());
                    estado.getCidades().forEach(Cidade::mostrarDados);
                    });
                });
            });
    }

    private Optional<Continente> continenteValido(Continente continente){
        Set<Pais> paisesValidos = continente.getPaises().stream()
                .map(this::paisValido)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toSet());

        if(paisesValidos.isEmpty())return  Optional.empty();
        return Optional.of(new Continente(continente.getNome(), paisesValidos));
    }

    private Optional<Pais> paisValido(Pais pais){
        Set<Estado> estadosValidos = pais.getEstados().stream()
                .map(this::estadoValido)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toSet());

        if (estadosValidos.isEmpty() || !ehCidadeValida(pais.getCapital())) return Optional.empty();

        try {
            return Optional.of(new Pais(pais.getNome(), estadosValidos, pais.getCapital()));
        }
        catch (CapitalException e){
            System.out.println("Erro ao fazer relatorio/rota de entrega: " + e.getMessage());
        }

        return  Optional.empty();
    }

    private Optional<Estado> estadoValido(Estado estado) {
        if(!ehCidadeValida(estado.getCapital())){
            return Optional.empty();
        }
        Set<Cidade> cidadesValidas = estado.getCidades().stream()
                .filter(this::ehCidadeValida)
                .collect(Collectors.toSet());

        try {
            return Optional.of(new Estado(estado.getNome(), cidadesValidas, estado.getCapital()));
        }
        catch (CapitalException e) {
            System.out.println("Erro ao fazer relatorio/rota de entrega: " + e.getMessage());
        }
        return Optional.empty();

    }

    private boolean ehCidadeValida(Cidade cidade){
        return cidade.getBonecas() + cidade.getCarrinhos() > cidade.getPopulacao() / 2;
    }

}
