package org.entities;

import java.security.InvalidParameterException;
import java.util.Objects;

public abstract class Localidade {
    protected String nome;
    protected int area;
    protected int populacao;

    public Localidade(String nome) {
        if(nome == null || nome.isEmpty()){
            throw new InvalidParameterException("Error: Deve ser um nome válido");
        }
        this.nome = nome;

    }

    public abstract int calcularArea();
    public abstract int calcularPopulacao();

    public abstract void mostrarDados();

    public String getNome(){
        return nome;
    }

    protected void setNome(String nome){
        this.nome = nome;
    }

    public int getArea() {
        return area;
    }

    public void setArea(int area) {
        this.area = area;
    }

    public int getPopulacao() {
        return populacao;
    }

    public void setPopulacao(int populacao) {
        this.populacao = populacao;
    }

    @Override
    public boolean equals(Object o){
        if(o == this) return true;
        if(o == null || o.getClass() != this.getClass()) return false;
        Localidade l = (Localidade) o;
        return this.nome.equals(l.nome) && this.area == l.area && this.populacao == l.populacao;
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.nome, this.area, this.populacao);
    }
}
