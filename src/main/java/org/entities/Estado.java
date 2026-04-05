package org.entities;
import org.entities.Localidade;
import org.exception.CapitalException;

import java.security.InvalidParameterException;
import java.util.HashSet;
import java.util.Set;

public class Estado extends Localidade {
    private Set<Cidade> cidades = new HashSet<>();
    private Cidade capital;

    @Override
    public int calcularArea() {
        return cidades.stream()
                .mapToInt(Cidade::getArea)
                .sum();
    }

    @Override
    public int calcularPopulacao() {
        return cidades.stream()
                .mapToInt(Cidade::getPopulacao)
                .sum();
    }

    public Estado(String nome, Set<Cidade> cidades, Cidade capital) throws CapitalException{
        super(nome);

        if(capital == null || capital.getNome().isEmpty()){
            throw new CapitalException("Error: não é possivel ter um estado sem capital");
        }
        else if(cidades == null || cidades.isEmpty()) {
            throw new InvalidParameterException("Error: não é possivel ter um estado sem cidades.");
        }
        else if (!cidades.contains(capital)) {
            throw new CapitalException("Error: capital deve ser uma cidade de dentro do estado");
        }
        this.cidades = cidades;
        this.capital = capital;
        this.area = this.calcularArea();
        this.populacao = this.calcularPopulacao();
    }

    @Override
    public void mostrarDados(){
        System.out.println("Nome: " +nome);
        System.out.println("Area: "+ area+"m2");
        System.out.println("População: "+populacao);
        System.out.println("Cidades: ");
        this.cidades.forEach(c -> System.out.println(c.getNome()));
        this.cidades.forEach(c-> System.out.println(c));
        System.out.println("Capital: " + capital.getNome());
    }

    public Set<Cidade> getCidades() {
        return cidades;
    }

    public Cidade getCapital() {
        return capital;
    }



    public void setCidades(Set<Cidade> cidades) {
        this.cidades = cidades;
    }
}
