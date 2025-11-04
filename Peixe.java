package br.edu.atitus.naubert_migliavacca.zoo_digital.animais;
public abstract class Peixe extends Animal {
    public Peixe(String nome,int idade,String especie){super(nome,idade,especie);}
    public void soltarBolha(){System.out.println(getNome()+" soltou bolhas na água.");}
}