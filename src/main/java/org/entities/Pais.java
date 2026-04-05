package org.entities;

import org.exception.CapitalException;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class Pais extends Localidade {
    private Set<Estado> estados = new HashSet<>();
    private Cidade capital;

    @Override
    public int calcularArea() {
        return estados.stream()
                .mapToInt(Estado::getArea)
                .sum();
    }

    @Override
    public int calcularPopulacao() {
        return estados.stream()
                .mapToInt(Estado::getPopulacao)
                .sum();
    }


    public Pais(String nome, Set<Estado> estados, Cidade capital) throws CapitalException{
        super(nome);
        if(capital == null){
            throw new CapitalException("Error: Não é possivel ter um país sem capital");
        }
        else if(estados == null || estados.isEmpty()){
            throw new InvalidParameterException("Error: Capital deve ser um Estado ou cidade do Pais");
        }
        else if(!CapitalValida(estados, capital)){
            throw new InvalidParameterException("Error:Capital deve ser um Estado ou cidade do Pais");
        }
        this.estados = estados;
        this.capital = capital;
        this.area = this.calcularArea();
        this.populacao = this.calcularPopulacao();

    }
    @Override
    public void mostrarDados(){
        System.out.println("Nome: " + nome);
        System.out.println("Area: " + area+ "m2");
        System.out.println("Populacao: " + populacao);
        System.out.println("Capital: " + capital.getNome());
        System.out.println("Estados: ");
        this.estados.forEach(e -> System.out.println(e.getNome()));
    }

    public void printCapital(){
        System.out.println(capital);
    }

    public boolean CapitalValida(Set<Estado> estados, Cidade c){
        return estados.stream()
                .anyMatch(e-> e.getCidades().contains(c));
    }

    public Set<Estado> getEstados() {
        return estados;
    }

    public void setEstados(Set<Estado> estados) {
        this.estados = estados;
    }

    public Cidade getCapital() {
        return capital;
    }

    public void setCapital(Cidade capital) {
        this.capital = capital;
    }
}
