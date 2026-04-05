package org.entities;

import org.entities.Localidade;

import java.security.InvalidParameterException;
import java.util.Random;

public class Cidade extends Localidade {

    int carrinhos;
    int bonecas;

    @Override
    public void mostrarDados(){
        System.out.println("\t\t\tCidade: "+ this.nome);
        System.out.println("\t\t\t\tArea: "+ this.area +"m2");
        System.out.println("\t\t\t\tPopulação: "+ this.populacao);
        System.out.println("\t\t\t\tCarrinhos: " + this.carrinhos);
        System.out.println("\t\t\t\tBonecas: "+ this.bonecas);
    }

    public Cidade(String nome, int area, int populacao){
        super(nome);

        if(populacao < 0 || area < 0){
            throw new InvalidParameterException("Error: area e população devem ser positivos");
        }
        this.area = area;
        this.populacao = populacao;
        carrinhos = probabilRand();
        bonecas = probabilRand();

    }

    @Override
    public int calcularArea() {
        if(this.area < 0){
            throw new InvalidParameterException("Error: Area deve ser um valor positivo");
        }
        else return this.area;
    }

    @Override
    public int calcularPopulacao() {
        if(populacao < 0){
            throw new InvalidParameterException("Error: População deve ser um valor positivo");
        }
        return populacao;
    }

    public int getCarrinhos() {
        return carrinhos;
    }

    public void setCarrinhos(int carrinhos) {
        this.carrinhos = carrinhos;
    }

    public int getBonecas() {
        return bonecas;
    }

    public void setBonecas(int bonecas) {
        this.bonecas = bonecas;
    }

    private int probabilRand(){
        return (int) (populacao / 2 *  Math.random());
    }
}
