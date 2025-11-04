package br.edu.atitus.naubert_migliavacca.zoo_digital.animais;
public abstract class Ave extends Animal {
    public Ave(String nome,int idade,String especie){super(nome,idade,especie);}
    public void construirNinho(){System.out.println(getNome()+" está construindo um ninho.");}
}