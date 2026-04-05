package org.entities;
import org.entities.Localidade;
import org.entities.Pais;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Continente extends Localidade {
    private Set<Pais> paises = new HashSet<>();

    public Continente(String nome, Set<Pais> paises){
        super(nome);
        if (paises == null || paises.isEmpty()) {
            throw new InvalidParameterException("Error: continente deve ter paises");
        }
        this.paises = paises;
        this.area = this.calcularArea();
        this.populacao = this.calcularPopulacao();
    }

    public int calcularArea(){
        int total = paises.stream()
                .mapToInt(Pais::getArea)
                .sum();
        if(total > 0){
            this.area = total;
            return area;
        }
        else return 0;

    }
    @Override
    public int calcularPopulacao(){
        int  total = paises.stream()
                .mapToInt(Pais::getPopulacao)
                .sum();
        if(total > 0) {
             this.populacao = total;
             return populacao;
        }
        else return 0;
    }

    public int calcularDensidade(){
        int hab = paises.stream().mapToInt(Pais::getArea).sum();
        int pop = paises.stream().mapToInt(Pais::getPopulacao).sum();
        return  (pop / hab ) > 0 ? (pop / hab) : 0;
    }

    public boolean contemPais(Pais p){
        return paises.contains(p);
    }
    @Override
    public void mostrarDados(){
        System.out.println("Nome: " + nome);
        System.out.println("Area: " + area+"m2");
        System.out.println("Populacao: " + populacao);
        System.out.println("Paises: ");
        this.paises.forEach(p -> System.out.println("\t" +p.getNome()));
    }

    public Set<Pais> getPaises() {
        return paises;
    }

    public void setPaises(Set<Pais> paises) {
        this.paises = paises;
    }
}
